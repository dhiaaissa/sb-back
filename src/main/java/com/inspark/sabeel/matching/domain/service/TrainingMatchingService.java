package com.inspark.sabeel.matching.domain.service;

import static com.inspark.sabeel.matching.domain.utils.GeoUtils.*;
import static com.inspark.sabeel.matching.domain.utils.GeoUtils.roundTravelTime;

import com.inspark.sabeel.exception.NotFoundException;
import com.inspark.sabeel.matching.domain.enums.DistanceCategory;
import com.inspark.sabeel.matching.domain.model.MatchedTraining;
import com.inspark.sabeel.matching.domain.port.input.TrainingMatchingUseCases;
import com.inspark.sabeel.matching.domain.utils.GeoUtils;
import com.inspark.sabeel.partners.domain.model.Training;
import com.inspark.sabeel.partners.domain.port.output.Trainings;
import com.inspark.sabeel.users.domain.model.User;
import com.inspark.sabeel.users.domain.port.output.Users;
import java.math.BigDecimal;
import java.time.Duration;
import java.time.Instant;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class TrainingMatchingService implements TrainingMatchingUseCases {

    private final Trainings trainings;
    private final Users users;

    /**
     * Generic recommendation method
     *
     * @param userId User ID
     * @return A sorted list of recommended items
     */
    @Override
    public Page<MatchedTraining> matchTrainings(
            UUID userId,
            Pageable pageable,
            Double currentLatitude,
            Double currentLongitude,
            Boolean matchWithCurrentLocation,
            int searchDistanceInKm) {
        User user = users.findById(userId)
                .orElseThrow(() -> new NotFoundException(NotFoundException.NotFoundExceptionType.USER_NOT_FOUND));

        if (user.getLocation() == null && !matchWithCurrentLocation) {
            Page<Training> page = trainings.findAllPaginated("", pageable, null);

            List<MatchedTraining> matchedTrainings = page.stream()
                    .map(jobOffer -> createMatchedTraining(jobOffer, user))
                    .toList();
            return new PageImpl<>(matchedTrainings, page.getPageable(), page.getTotalElements());
        }

        Page<Training> page = findTrainings(
                user, pageable, currentLatitude, currentLongitude, matchWithCurrentLocation, searchDistanceInKm * 1000);

        List<MatchedTraining> matchedTrainings = page.stream()
                .map(training -> createMatchedTraining(training, user))
                .sorted(Comparator.comparing(MatchedTraining::getDistanceInKm, Comparator.reverseOrder()))
                .toList();

        return new PageImpl<>(matchedTrainings, page.getPageable(), page.getTotalElements());
    }

    private Page<Training> findTrainings(
            User user,
            Pageable pageable,
            Double currentLatitude,
            Double currentLongitude,
            Boolean matchWithCurrentLocation,
            int distance) {

        int multipliedDistance = distance;
        Page<Training> page;
        int attemptCount = 0;

        if (matchWithCurrentLocation) {
            page = trainings.findNearbyTrainings(currentLatitude, currentLongitude, multipliedDistance, pageable);

            while (page.isEmpty() && attemptCount < 5) {
                multipliedDistance *= 5;
                page = trainings.findNearbyTrainings(currentLatitude, currentLongitude, multipliedDistance, pageable);
                attemptCount++;
            }
        } else {
            page = trainings.findNearbyTrainings(
                    user.getLocation().getLatitude(), user.getLocation().getLongitude(), multipliedDistance, pageable);
            while (page.isEmpty() && attemptCount < 5) {
                multipliedDistance *= 5;
                page = trainings.findNearbyTrainings(
                        user.getLocation().getLatitude(),
                        user.getLocation().getLongitude(),
                        multipliedDistance,
                        pageable);
                attemptCount++;
            }
        }
        return page;
    }

    private MatchedTraining createMatchedTraining(Training training, User user) {
        if (user.getLocation() == null) {
            return new MatchedTraining(
                    training,
                    0,
                    0,
                    0,
                    0,
                    0,
                    DistanceCategory.UNKNOWN,
                    Duration.between(training.getCreatedAt(), Instant.now()).toDays());
        }

        double distanceInMeters = calculateDistanceInMeters(user, training);
        DistanceCategory distanceCategory = categorizeDistance(distanceInMeters);
        BigDecimal roundedDistanceInMeters = roundDistance(distanceInMeters);
        BigDecimal roundedDistanceInKm = roundDistance(distanceInMeters / 1000);
        double travelTimeByCar = GeoUtils.calculateEstimatedTCarTravelTime(roundedDistanceInKm.doubleValue());
        double travelTimeByBike = GeoUtils.calculateEstimatedBikeTravelTime(roundedDistanceInKm.doubleValue());
        double travelTimeByFoot = GeoUtils.calculateEstimatedFootTravelTime(roundedDistanceInKm.doubleValue());
        BigDecimal roundedTravelTimeByCar = roundTravelTime(travelTimeByCar);
        BigDecimal roundedTravelTimeByBike = roundTravelTime(travelTimeByBike);
        BigDecimal roundedTravelTimeByFoot = roundTravelTime(travelTimeByFoot);

        return new MatchedTraining(
                training,
                roundedDistanceInMeters.doubleValue(),
                roundedDistanceInKm.doubleValue(),
                roundedTravelTimeByCar.doubleValue(),
                roundedTravelTimeByBike.doubleValue(),
                roundedTravelTimeByFoot.doubleValue(),
                distanceCategory,
                Duration.between(training.getCreatedAt(), Instant.now()).toDays());
    }

    private double calculateDistanceInMeters(User user, Training training) {
        return GeoUtils.calculateDistanceInMeters(
                user.getLocation().getLatitude(),
                user.getLocation().getLongitude(),
                training.getLocation().getLatitude(),
                training.getLocation().getLongitude());
    }
}
