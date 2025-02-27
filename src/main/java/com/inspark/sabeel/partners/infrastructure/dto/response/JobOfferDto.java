package com.inspark.sabeel.partners.infrastructure.dto.response;

import com.inspark.sabeel.partners.domain.enums.*;
import com.inspark.sabeel.partners.domain.model.Skill;
import java.time.Instant;
import java.util.Set;
import java.util.UUID;

public record JobOfferDto(
    UUID id,
    String title,
    String description,
    String domain,
    OpportunityType type,
    AudienceType targetAudience,
    DurationType duration,
    EmploymentType employmentType,
    String sector,
    Set<Skill> skills,
    Instant createdAt,
    Instant updatedAt) {}
