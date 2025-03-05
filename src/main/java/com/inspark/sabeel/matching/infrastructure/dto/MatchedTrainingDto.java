package com.inspark.sabeel.matching.infrastructure.dto;

import com.inspark.sabeel.matching.domain.enums.DistanceCategory;
import com.inspark.sabeel.partners.infrastructure.dto.response.TrainingDto;

public record MatchedTrainingDto(
        TrainingDto training,
        double distanceInMeters,
        double distanceInKm,
        double estimatedTravelTimeByCarInMinutes,
        double estimatedTravelTimeByBikeInMinutes,
        double estimatedTravelTimeByFootInMinutes,
        DistanceCategory distanceCategory,
        long daysSincePosted) {}
