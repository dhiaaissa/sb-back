package com.inspark.sabeel.matching.domain.service;

import com.inspark.sabeel.partners.infrastructure.entity.JobOfferEntity;
import com.inspark.sabeel.partners.infrastructure.repository.JobOfferRepository;
import com.inspark.sabeel.users.infrastructure.entity.UserEntity;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;
import java.time.Instant;
import java.util.*;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class MatchingService {

  private static final double AVERAGE_CAR_SPEED_KM_PER_HOUR = 60;
  private static final double AVERAGE_BIKE_SPEED_KM_PER_HOUR = 20;
  private static final double AVERAGE_WALKING_SPEED_KM_PER_HOUR = 5;
  private final JobOfferRepository jobOffers;

  /**
   * Generic recommendation method
   *
   * @param user The user profile
   * @param scoreThreshold Minimum matching score
   * @return A sorted list of recommended items
   */
  public MatchingList<MatchedJobOfferDto> matchJobOffers(UserEntity user, int scoreThreshold) {

    if (user.getLocation() == null) {
      log.error("User location is null");
      return new MatchingList<>(Collections.emptyList(), 0, 0);
    }

    double searchDistanceInMeters = 5 * 1000; // 5 km

    // Fetch nearby job offers
    List<JobOfferEntity> items =
        jobOffers.findNearbyJobOffers(
            user.getLocation().getLatitude(),
            user.getLocation().getLongitude(),
            searchDistanceInMeters);

    log.info("Found {} nearby job offers", items.size());

    // Calculate the total count of nearby job offers
    int totalCount = items.size();

    // Map job offers to MatchedJobOfferDto with distance and metadata
    List<MatchedJobOfferDto> matchedJobOffers =
        items.stream()
            .map(
                jobOffer -> {
                  // Calculate the distance between the user and the job offer
                  double distance =
                      calculateDistance(
                          user.getLocation().getLatitude(),
                          user.getLocation().getLongitude(),
                          jobOffer.getLocation().getLatitude(),
                          jobOffer.getLocation().getLongitude());

                  boolean isExactMatch = Math.abs(distance) < 1;

                  String distanceCategory;
                  if (distance / 1000 <= 5) {
                    distanceCategory = "Nearby";
                  } else if (distance / 1000 <= 20) {
                    distanceCategory = "Close";
                  } else {
                    distanceCategory = "Far";
                  }

                  // Round distance values
                  BigDecimal roundedDistanceInMeters =
                      new BigDecimal(distance).setScale(3, RoundingMode.HALF_UP);
                  BigDecimal roundedDistanceInKm =
                      new BigDecimal(distance / 1000).setScale(3, RoundingMode.HALF_UP);

                  // Calculate travel times
                  double travelTimeByCar =
                      calculateEstimatedTravelTime(
                          roundedDistanceInKm.doubleValue(), AVERAGE_CAR_SPEED_KM_PER_HOUR);
                  double travelTimeByBike =
                      calculateEstimatedTravelTime(
                          roundedDistanceInKm.doubleValue(), AVERAGE_BIKE_SPEED_KM_PER_HOUR);
                  double travelTimeByFoot =
                      calculateEstimatedTravelTime(
                          roundedDistanceInKm.doubleValue(), AVERAGE_WALKING_SPEED_KM_PER_HOUR);

                  // Round travel times
                  BigDecimal roundedTravelTimeByCar =
                      new BigDecimal(travelTimeByCar).setScale(3, RoundingMode.HALF_UP);
                  BigDecimal roundedTravelTimeByBike =
                      new BigDecimal(travelTimeByBike).setScale(3, RoundingMode.HALF_UP);
                  BigDecimal roundedTravelTimeByFoot =
                      new BigDecimal(travelTimeByFoot).setScale(3, RoundingMode.HALF_UP);

                  // Create MatchedJobOfferDto
                  return new MatchedJobOfferDto(
                      jobOffer,
                      roundedDistanceInMeters.doubleValue(),
                      roundedDistanceInKm.doubleValue(),
                      isExactMatch,
                      roundedTravelTimeByCar.doubleValue(),
                      roundedTravelTimeByBike.doubleValue(),
                      roundedTravelTimeByFoot.doubleValue(),
                      distanceCategory,
                      Duration.between(jobOffer.getCreatedAt(), Instant.now()).toDays());
                })
            .collect(Collectors.toList());

    // Calculate the count of exact matches
    long exactMatchCount =
        matchedJobOffers.stream().filter(MatchedJobOfferDto::isExactMatch).count();

    // Return the result as a MatchingList
    return new MatchingList<>(matchedJobOffers, totalCount, (int) exactMatchCount);
  }

  // Helper method to calculate distance using Haversine formula
  private double calculateDistance(double lat1, double lon1, double lat2, double lon2) {
    final int R = 6371; // Earth's radius in kilometers
    double latDistance = Math.toRadians(lat2 - lat1);
    double lonDistance = Math.toRadians(lon2 - lon1);
    double a =
        Math.sin(latDistance / 2) * Math.sin(latDistance / 2)
            + Math.cos(Math.toRadians(lat1))
                * Math.cos(Math.toRadians(lat2))
                * Math.sin(lonDistance / 2)
                * Math.sin(lonDistance / 2);
    double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
    return R * c * 1000; // Convert kilometers to meters
  }

  /**
   * Calculates the estimated travel time in minutes based on the distance and average speed.
   *
   * @param distanceInKm The distance in kilometers.
   * @param averageSpeedKmPerHour The average speed in kilometers per hour.
   * @return The estimated travel time in minutes.
   */
  private double calculateEstimatedTravelTime(double distanceInKm, double averageSpeedKmPerHour) {
    if (averageSpeedKmPerHour <= 0) {
      throw new IllegalArgumentException("Average speed must be greater than 0.");
    }

    // Calculate travel time in hours and convert to minutes
    double travelTimeInHours = distanceInKm / averageSpeedKmPerHour;
    return travelTimeInHours * 60; // Convert hours to minutes
  }

  //  public AbstractMap.SimpleEntry<JobOffer, Double> calculateGlobalScore(JobOffer item, User
  // user) {
  //    try {
  //
  //      double totalScore = calculateScore(item, user);
  //      //  Return the job offer and its total score
  //      return new AbstractMap.SimpleEntry<>(item, totalScore);
  //    } catch (Exception e) {
  //      log.error("Error calculating global score", e);
  //      return new AbstractMap.SimpleEntry<>(item, 0d);
  //    }
  //  }
  //
  //  private double calculateScore(JobOffer item, User user) {
  //    double score = 0;
  //
  //    if (hasMatchingDiplomaType(item, user)) {
  //      score++;
  //    }
  //    //
  //    //    if (hasMatchingGoals(jobOffer, talent)) {
  //    //      score = score + 0.5;
  //    //    }
  //    //
  //    //    if (hasMatchingWorkMode(jobOffer, talent)) {
  //    //      score = score + 0.5;
  //    //    }
  //
  //    return score;
  //  }
  //
  //  private boolean hasMatchingDiplomaType(JobOffer jobOffer, User user) {
  //    //    return jobOffer.getRequiredDiploma().equals(user.
  //    return true;
  //  }
  //
  //  public List<JobOffer> findNearbyJobs(User user, List<JobOffer> jobs, double maxDistanceKm) {
  //    return jobs.stream()
  //        .filter(
  //            job ->
  //                GeoUtils.haversineDistance(
  //                        user.getLocation().getLatitude(), user.getLocation().getLatitude(),
  //                        job.getLocation().getLatitude(), job.getLocation().getLongitude())
  //                    <= maxDistanceKm)
  //        .collect(Collectors.toList());
  //  }
}
