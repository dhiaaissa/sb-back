package com.inspark.sabeel.gamification.infra.entities;

import com.inspark.sabeel.shared.AbstractAuditingEntity;
import com.inspark.sabeel.users.infrastructure.entity.UserEntity;
import jakarta.persistence.*;
import java.util.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "gamification_points")
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Getter
@Setter
public class PointsEntity extends AbstractAuditingEntity {

  @Id @GeneratedValue private UUID id;

  @OneToOne
  @JoinColumn(name = "user_id", nullable = false, unique = true)
  private UserEntity user;

  @Column(name = "total_points", nullable = false)
  private int totalPoints;

  @Column(name = "profile_completion_points", nullable = false)
  private int profileCompletionPoints;

  @Column(name = "survey_points", nullable = false)
  private int surveyPoints;

  @Column(name = "daily_challenge_points", nullable = false)
  private int dailyChallengePoints;

  @Column(name = "daily_checkout", nullable = false)
  @Temporal(TemporalType.TIMESTAMP)
  private Date dailyCheckout;

  @Column(name = "streak_of_days", nullable = false)
  private int streakOfDays;

  @Column(name = "is_journey_checked_in", nullable = false)
  private boolean isJourneyCheckedIn;
}
