package com.inspark.sabeel.survey.infrastructure.entities;

import com.inspark.sabeel.shared.AbstractAuditingEntity;
import com.inspark.sabeel.users.infrastructure.entity.UserEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Getter
@Setter
@RequiredArgsConstructor
@Table(name = "psychological_state")
public class PsychologicalStateEntity extends AbstractAuditingEntity {
  @Id @GeneratedValue private UUID id;
  private double score;
  private String stateDescription;
  private int totalScore;
  private int maxPossibleScore;

  @ManyToOne private UserEntity user;
}
