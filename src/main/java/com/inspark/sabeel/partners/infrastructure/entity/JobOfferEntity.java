package com.inspark.sabeel.partners.infrastructure.entity;

import static jakarta.persistence.EnumType.STRING;

import com.inspark.sabeel.partners.domain.enums.EmploymentType;
import jakarta.persistence.*;
import java.util.Set;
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
@Table(name = "job_offers")
public class JobOfferEntity extends OpportunityEntity {
  @Enumerated(STRING)
  @Column(name = "employment_type", nullable = false)
  private EmploymentType employmentType;

  @Column(name = "sector", nullable = false)
  private String sector;

  @ManyToMany
  @JoinTable(
      name = "job_offer_skills",
      joinColumns = @JoinColumn(name = "job_offer_id"),
      inverseJoinColumns = @JoinColumn(name = "skill_id"))
  private Set<SkillEntity> skills;
}
