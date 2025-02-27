package com.inspark.sabeel.partners.domain.model;

import com.inspark.sabeel.partners.domain.enums.EmploymentType;
import com.inspark.sabeel.partners.infrastructure.entity.SkillEntity;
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
public class JobOffer extends Opportunity {

  private EmploymentType employmentType;

  private String sector;

  private Set<SkillEntity> skills;
}
