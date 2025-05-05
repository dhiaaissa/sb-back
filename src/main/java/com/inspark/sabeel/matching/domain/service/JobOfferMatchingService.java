package com.inspark.sabeel.matching.domain.service;

import static com.inspark.sabeel.matching.domain.utils.GeoUtils.*;

import com.inspark.sabeel.exception.NotFoundException;
import com.inspark.sabeel.matching.domain.enums.DistanceCategory;
import com.inspark.sabeel.matching.domain.model.MatchedJobOffer;
import com.inspark.sabeel.matching.domain.port.input.JobOfferMatchingUseCases;
import com.inspark.sabeel.matching.domain.port.output.MatchedJobOffers;
import com.inspark.sabeel.matching.domain.utils.GeoUtils;
import com.inspark.sabeel.notification.domain.enums.NotificationType;
import com.inspark.sabeel.notification.domain.model.Notification;
import com.inspark.sabeel.notification.domain.service.NotificationnService;
import com.inspark.sabeel.partners.domain.model.JobOffer;
import com.inspark.sabeel.partners.domain.port.output.JobOffers;
import com.inspark.sabeel.profilling.domain.model.Education;
import com.inspark.sabeel.profilling.domain.model.WorkExperience;
import com.inspark.sabeel.profilling.domain.port.output.EducationPort;
import com.inspark.sabeel.profilling.domain.port.output.WorkExperiencePort;
import com.inspark.sabeel.users.domain.model.User;
import com.inspark.sabeel.users.domain.port.output.Users;
import java.math.BigDecimal;
import java.time.Duration;
import java.time.Instant;
import java.util.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class JobOfferMatchingService implements JobOfferMatchingUseCases {

  private final JobOffers jobOffers;
  private final Users users;
  private final WorkExperiencePort workExperiencePort;
  private final EducationPort educationPort;
  private final MatchedJobOffers matchedJobOffers;
	private final NotificationnService notificationService;

  /**
   * Generic recommendation method
   *
   * @param userId User ID
   * @return A sorted list of recommended items
   */
  @Override
  public Page<MatchedJobOffer> matchJobOffers(
      UUID userId,
      Pageable pageable,
      Double currentLatitude,
      Double currentLongitude,
      Boolean matchWithCurrentLocation,
      int searchDistanceInKm) {

    User user =
        users
            .findById(userId)
            .orElseThrow(
                () ->
                    new NotFoundException(NotFoundException.NotFoundExceptionType.USER_NOT_FOUND));

    WorkExperience workExperience = workExperiencePort.getByUserId(userId);
    Education education = educationPort.getByUserId(userId);

    if (user.getLocation() == null && !matchWithCurrentLocation) {
      Page<JobOffer> page = jobOffers.findAllPaginated("", pageable, null);

      List<MatchedJobOffer> matchedJobOffers =
          page.stream()
              .map(jobOffer -> createMatchedJobOffer(jobOffer, user, workExperience, education))
              .toList();
      return new PageImpl<>(matchedJobOffers, page.getPageable(), page.getTotalElements());
    }

    Page<JobOffer> page =
        findJobOffers(
            user,
            pageable,
            currentLatitude,
            currentLongitude,
            matchWithCurrentLocation,
            searchDistanceInKm * 1000);

    List<MatchedJobOffer> newMatches =
        page.stream()
            .map(jobOffer -> createMatchedJobOffer(jobOffer, user, workExperience, education))
            .toList();

    // Fetch existing matched job offers for this user
    List<MatchedJobOffer> existingMatches = matchedJobOffers.findByUserId(userId);

    // Collect IDs of outdated matches
    List<UUID> matchesToDelete =
        existingMatches.stream()
            .filter(
                existingMatch ->
                    newMatches.stream()
                        .anyMatch(
                            newMatch ->
                                existingMatch.getUser().getId().equals(newMatch.getUser().getId())
                                    && existingMatch
                                        .getJobOffer()
                                        .getId()
                                        .equals(newMatch.getJobOffer().getId())))
            .map(MatchedJobOffer::getId)
            .toList();

    // Perform a batch delete
    if (!matchesToDelete.isEmpty()) {
      matchedJobOffers.deleteAllByIdInBatch(matchesToDelete);
    }

    // Save all new matches
    if (!newMatches.isEmpty()) {
      matchedJobOffers.createBatch(newMatches);
    }
	  for (MatchedJobOffer match : newMatches) {
		  Notification notification = Notification.builder()
			  .id(UUID.randomUUID())
			  .type(NotificationType.OPPORTUNITY_ADDED)
			  .userId(match.getUser().getId())
			  .isRead(false)
			  .data(Map.of(
				  "jobTitle", match.getJobOffer().getTitle(),
				  "domain", match.getJobOffer().getDomain(),
				  "jobOfferId", match.getJobOffer().getId().toString()
			  ))
			  .build();

		  notificationService.sendNotification(notification);
	  }

    return new PageImpl<>(newMatches, page.getPageable(), page.getTotalElements());
  }

  private Page<JobOffer> findJobOffers(
      User user,
      Pageable pageable,
      Double currentLatitude,
      Double currentLongitude,
      Boolean matchWithCurrentLocation,
      int distance) {

    int multipliedDistance = distance;
    Page<JobOffer> page;
    int attemptCount = 0;

    if (matchWithCurrentLocation) {
      page =
          jobOffers.findNearbyJobOffers(
              currentLatitude, currentLongitude, multipliedDistance, pageable);
      while (page.isEmpty() && attemptCount < 5) {
        multipliedDistance *= 5;
        page =
            jobOffers.findNearbyJobOffers(
                currentLatitude, currentLongitude, multipliedDistance, pageable);
        attemptCount++;
      }
    } else {
      page =
          jobOffers.findNearbyJobOffers(
              user.getLocation().getLatitude(),
              user.getLocation().getLongitude(),
              multipliedDistance,
              pageable);
      while (page.isEmpty() && attemptCount < 5) {
        multipliedDistance *= 5;
        page =
            jobOffers.findNearbyJobOffers(
                user.getLocation().getLatitude(),
                user.getLocation().getLongitude(),
                multipliedDistance,
                pageable);
        attemptCount++;
      }
    }

    return page;
  }

  private MatchedJobOffer createMatchedJobOffer(
      JobOffer jobOffer, User user, WorkExperience workExperience, Education education) {

    if (user.getLocation() == null) {
      JobOfferScorer.ScoringResult scoringResult =
          JobOfferScorer.calculateScore(jobOffer, user, workExperience, education);
      return new MatchedJobOffer(
          null,
          jobOffer,
          0,
          0,
          false,
          scoringResult.score(),
          user,
          scoringResult.matchingCriteria(),
          scoringResult.missingUserData(),
          0,
          0,
          0,
          DistanceCategory.UNKNOWN,
          Duration.between(jobOffer.getCreatedAt(), Instant.now()).toDays(),
          Instant.now());

    }
    double distanceInMeters = calculateDistanceInMeters(user, jobOffer);
    boolean isExactMatch = Math.abs(distanceInMeters) < 1;
    DistanceCategory distanceCategory = categorizeDistance(distanceInMeters);
    BigDecimal roundedDistanceInMeters = roundDistance(distanceInMeters);
    BigDecimal roundedDistanceInKm = roundDistance(distanceInMeters / 1000);
    double travelTimeByCar =
        GeoUtils.calculateEstimatedTCarTravelTime(roundedDistanceInKm.doubleValue());
    double travelTimeByBike =
        GeoUtils.calculateEstimatedBikeTravelTime(roundedDistanceInKm.doubleValue());
    double travelTimeByFoot =
        GeoUtils.calculateEstimatedFootTravelTime(roundedDistanceInKm.doubleValue());
    BigDecimal roundedTravelTimeByCar = roundTravelTime(travelTimeByCar);
    BigDecimal roundedTravelTimeByBike = roundTravelTime(travelTimeByBike);
    BigDecimal roundedTravelTimeByFoot = roundTravelTime(travelTimeByFoot);

    JobOfferScorer.ScoringResult scoringResult =
        JobOfferScorer.calculateScore(jobOffer, user, workExperience, education);

    return new MatchedJobOffer(
        null,
        jobOffer,
        roundedDistanceInMeters.doubleValue(),
        roundedDistanceInKm.doubleValue(),
        isExactMatch,
        scoringResult.score(),
        user,
        scoringResult.matchingCriteria(),
        scoringResult.missingUserData(),
        roundedTravelTimeByCar.doubleValue(),
        roundedTravelTimeByBike.doubleValue(),
        roundedTravelTimeByFoot.doubleValue(),
        distanceCategory,
        Duration.between(jobOffer.getCreatedAt(), Instant.now()).toDays(),
        Instant.now());
  }

  private double calculateDistanceInMeters(User user, JobOffer jobOffer) {
    return GeoUtils.calculateDistanceInMeters(
        user.getLocation().getLatitude(),
        user.getLocation().getLongitude(),
        jobOffer.getLocation().getLatitude(),
        jobOffer.getLocation().getLongitude());
  }



}
