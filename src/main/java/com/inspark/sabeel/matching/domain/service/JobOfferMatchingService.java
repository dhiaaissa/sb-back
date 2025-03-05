package com.inspark.sabeel.matching.domain.service;

import static com.inspark.sabeel.matching.domain.utils.GeoUtils.*;

import com.inspark.sabeel.exception.NotFoundException;
import com.inspark.sabeel.matching.domain.enums.DistanceCategory;
import com.inspark.sabeel.matching.domain.model.MatchedJobOffer;
import com.inspark.sabeel.matching.domain.utils.GeoUtils;
import com.inspark.sabeel.partners.domain.model.JobOffer;
import com.inspark.sabeel.partners.domain.port.output.JobOffers;
import com.inspark.sabeel.profilling.domain.model.WorkExperience;
import com.inspark.sabeel.profilling.domain.port.output.Educations;
import com.inspark.sabeel.profilling.domain.port.output.WorkExperiences;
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
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class JobOfferMatchingService {

    private final JobOffers jobOffers;
    private final Users users;
    private final WorkExperiences workExperiences;
    private final Educations educations;

    /**
     * Generic recommendation method
     *
     * @param userId User ID
     * @return A sorted list of recommended items
     */
    public Page<MatchedJobOffer> matchJobOffers(
            UUID userId,
            int limit,
            Double currentLatitude,
            Double currentLongitude,
            Boolean matchWithCurrentLocation,
            int searchDistanceInKm) {
        User user = users.findById(userId)
                .orElseThrow(() -> new NotFoundException(NotFoundException.NotFoundExceptionType.USER_NOT_FOUND));

        WorkExperience workExperience = workExperiences.getByUserId(userId);

        if (user.getLocation() == null && !matchWithCurrentLocation) {
            log.error("Cannot match job offers without a location");
            return new PageImpl<>(Collections.emptyList());
        }

        Page<JobOffer> page = findJobOffers(
                user, limit, currentLatitude, currentLongitude, matchWithCurrentLocation, searchDistanceInKm * 1000);

        List<MatchedJobOffer> matchedJobOffers = page.stream()
                .map(jobOffer -> createMatchedJobOffer(jobOffer, user, workExperience))
                .sorted(Comparator.comparing(MatchedJobOffer::getMatchingScore, Comparator.reverseOrder()))
                .toList();

        return new PageImpl<>(matchedJobOffers, page.getPageable(), page.getTotalElements());
    }

    private Page<JobOffer> findJobOffers(
            User user,
            int limit,
            Double currentLatitude,
            Double currentLongitude,
            Boolean matchWithCurrentLocation,
            int searchDistanceInKm) {

        if (matchWithCurrentLocation) {
            return jobOffers.findNearbyJobOffers(currentLatitude, currentLongitude, searchDistanceInKm, limit);
        } else {
            return jobOffers.findNearbyJobOffers(
                    user.getLocation().getLatitude(), user.getLocation().getLongitude(), searchDistanceInKm, limit);
        }
    }

    private MatchedJobOffer createMatchedJobOffer(JobOffer jobOffer, User user, WorkExperience workExperience) {
        double distanceInMeters = calculateDistanceInMeters(user, jobOffer);
        boolean isExactMatch = Math.abs(distanceInMeters) < 1;
        DistanceCategory distanceCategory = categorizeDistance(distanceInMeters);
        BigDecimal roundedDistanceInMeters = roundDistance(distanceInMeters);
        BigDecimal roundedDistanceInKm = roundDistance(distanceInMeters / 1000);
        double travelTimeByCar = GeoUtils.calculateEstimatedTCarTravelTime(roundedDistanceInKm.doubleValue());
        double travelTimeByBike = GeoUtils.calculateEstimatedBikeTravelTime(roundedDistanceInKm.doubleValue());
        double travelTimeByFoot = GeoUtils.calculateEstimatedFootTravelTime(roundedDistanceInKm.doubleValue());
        BigDecimal roundedTravelTimeByCar = roundTravelTime(travelTimeByCar);
        BigDecimal roundedTravelTimeByBike = roundTravelTime(travelTimeByBike);
        BigDecimal roundedTravelTimeByFoot = roundTravelTime(travelTimeByFoot);

        JobOfferScorer.ScoringResult scoringResult =
                JobOfferScorer.calculateScore(jobOffer, user, workExperience, distanceInMeters);

        return new MatchedJobOffer(
                jobOffer,
                roundedDistanceInMeters.doubleValue(),
                roundedDistanceInKm.doubleValue(),
                isExactMatch,
                scoringResult.score(),
                scoringResult.matchingCriteria(),
                scoringResult.missingUserData(),
                roundedTravelTimeByCar.doubleValue(),
                roundedTravelTimeByBike.doubleValue(),
                roundedTravelTimeByFoot.doubleValue(),
                distanceCategory,
                Duration.between(jobOffer.getCreatedAt(), Instant.now()).toDays());
    }

    private double calculateDistanceInMeters(User user, JobOffer jobOffer) {
        return GeoUtils.calculateDistanceInMeters(
                user.getLocation().getLatitude(),
                user.getLocation().getLongitude(),
                jobOffer.getLocation().getLatitude(),
                jobOffer.getLocation().getLongitude());
    }
}
