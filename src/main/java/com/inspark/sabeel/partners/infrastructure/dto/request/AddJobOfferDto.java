package com.inspark.sabeel.partners.infrastructure.dto.request;

import com.inspark.sabeel.partners.domain.enums.AudienceType;
import com.inspark.sabeel.partners.domain.enums.DurationType;
import com.inspark.sabeel.partners.domain.enums.EmploymentType;
import com.inspark.sabeel.partners.domain.enums.OpportunityType;
import com.inspark.sabeel.partners.domain.model.Skill;
import java.util.Set;

public record AddJobOfferDto(
    String title,
    String description,
    String domain,
    OpportunityType type,
    AudienceType targetAudience,
    DurationType duration,
    EmploymentType employmentType,
    String sector,
    Set<Skill> skills) {}
