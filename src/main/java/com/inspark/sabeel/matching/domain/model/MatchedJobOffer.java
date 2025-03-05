package com.inspark.sabeel.matching.domain.model;

import com.inspark.sabeel.matching.domain.enums.DistanceCategory;
import com.inspark.sabeel.partners.domain.model.JobOffer;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MatchedJobOffer {
    private JobOffer jobOffer;
    private double distanceInMeters;
    private double distanceInKm;
    private boolean isExactMatch;
    private double matchingScore;
    private List<String> matchingCriteria;
    private List<String> missingUserData;
    private double estimatedTravelTimeByCarInMinutes;
    private double estimatedTravelTimeByBikeInMinutes;
    private double estimatedTravelTimeByFootInMinutes;
    private DistanceCategory distanceCategory;
    private long daysSincePosted;
}
