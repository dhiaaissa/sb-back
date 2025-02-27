package com.inspark.sabeel.partners.domain.model;

import com.inspark.sabeel.partners.domain.enums.AudienceType;
import com.inspark.sabeel.partners.domain.enums.DurationType;
import com.inspark.sabeel.partners.domain.enums.OpportunityType;
import com.inspark.sabeel.shared.AbstractAuditingModel;
import jakarta.persistence.Column;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.UUID;

import static jakarta.persistence.EnumType.STRING;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class Opportunity extends AbstractAuditingModel {

  private UUID id;

  private String title;

  private String description;

  private String domain;

  private OpportunityType type;

  //  private PartnerEntity partner;
  private AudienceType targetAudience;

  private DurationType duration;
}
