package com.inspark.sabeel.matching.infrastructure.dto;

import com.inspark.sabeel.matching.domain.enums.DistanceCategory;
import com.inspark.sabeel.partners.infrastructure.dto.response.JobOfferDto;
import java.time.Instant;
import java.util.List;

public record MatchedJobOfferDto(
        JobOfferDto jobOffer,
        double distanceInMeters,
        double distanceInKm,
        boolean isExactMatch,
        double matchingScore,
        List<String> matchingCriteria,
        List<String> missingUserData,
        double estimatedTravelTimeByCarInMinutes,
        double estimatedTravelTimeByBikeInMinutes,
        double estimatedTravelTimeByFootInMinutes,
        DistanceCategory distanceCategory,
        long daysSincePosted,
        Instant matchedAt) {}
