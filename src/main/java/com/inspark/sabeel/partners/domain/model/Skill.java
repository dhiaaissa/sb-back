package com.inspark.sabeel.partners.domain.model;

import com.inspark.sabeel.shared.AbstractAuditingModel;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class Skill extends AbstractAuditingModel {
  private UUID id;
  private String name;

  private int profileUsageCount;

  private int jobOfferUsageCount;

  private double popularityScore;

  public double calculatePopularityScore(
      int profileUsageCount,
      int jobOfferUsageCount,
      int recentProfileUsageCount,
      int recentJobOfferUsageCount) {
    final double profileWeight = 0.6;
    final double jobOfferWeight = 0.4;
    final double recentBoost = 1.5;
    double baseScore = (profileUsageCount * profileWeight) + (jobOfferUsageCount * jobOfferWeight);

    double recentScore =
        (recentProfileUsageCount * profileWeight * recentBoost)
            + (recentJobOfferUsageCount * jobOfferWeight * recentBoost);

    return baseScore + recentScore;
  }
}
