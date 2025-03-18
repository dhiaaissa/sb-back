package com.inspark.sabeel.matching.domain.model;

import com.inspark.sabeel.matching.domain.enums.DistanceCategory;
import com.inspark.sabeel.partners.domain.model.JobOffer;
import com.inspark.sabeel.users.domain.model.User;
import java.time.Instant;
import java.util.List;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MatchedJobOffer {
    private UUID id;
    private JobOffer jobOffer;
    private double distanceInMeters;
    private double distanceInKm;
    private boolean isExactMatch;
    private double matchingScore;
    private User user;
    private List<String> matchingCriteria;
    private List<String> missingUserData;
    private double estimatedTravelTimeByCarInMinutes;
    private double estimatedTravelTimeByBikeInMinutes;
    private double estimatedTravelTimeByFootInMinutes;
    private DistanceCategory distanceCategory;
    private long daysSincePosted;
    private Instant matchedAt;
}
