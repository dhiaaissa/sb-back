package com.inspark.sabeel.matching.domain.service;

import com.inspark.sabeel.partners.infrastructure.entity.JobOfferEntity;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MatchedJobOfferDto {
  private JobOfferEntity jobOffer;
  private double distanceInMeters;
  private double distanceInKm;
  private boolean isExactMatch;
  private double estimatedTravelTimeByCarInMinutes;
  private double estimatedTravelTimeByBikeInMinutes;
  private double estimatedTravelTimeByFootInMinutes;
  private String distanceCategory;
  private long daysSincePosted;
}
