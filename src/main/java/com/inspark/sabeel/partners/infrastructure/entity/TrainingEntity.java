package com.inspark.sabeel.partners.infrastructure.entity;

import static jakarta.persistence.EnumType.STRING;

import com.inspark.sabeel.partners.domain.enums.TrainingRequirement;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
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
@Entity
@Table(name = "trainings")
public class TrainingEntity extends OpportunityEntity {

  @Enumerated(STRING)
  @Column(name = "requirement", nullable = false)
  private TrainingRequirement requirement;
}
