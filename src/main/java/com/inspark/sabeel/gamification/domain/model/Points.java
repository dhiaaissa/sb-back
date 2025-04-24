package com.inspark.sabeel.gamification.domain.model;

import com.inspark.sabeel.shared.AbstractAuditingModel;
import com.inspark.sabeel.users.domain.model.User;
import java.util.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class Points extends AbstractAuditingModel {
  private User user;
  private int totalPoints;
  private int profileCompletionPoints;
  private int surveyPoints;
  private int pointsPerSurvey;
  private int dailyChallengePoints;
  private Boolean isJourneyCheckedIn;
  private Date dailyCheckout;
  private int streakOfDays;
}
