package com.inspark.sabeel.partners.infrastructure.dto.response;

import com.inspark.sabeel.partners.domain.enums.AudienceType;
import com.inspark.sabeel.partners.domain.enums.DurationType;
import com.inspark.sabeel.partners.domain.enums.OpportunityType;
import com.inspark.sabeel.partners.domain.enums.TrainingRequirement;

import java.time.Instant;
import java.util.UUID;

public record TrainingDto(
    UUID id,
    String title,
    String description,
    String domain,
    OpportunityType type,
    AudienceType targetAudience,
    DurationType duration,
    TrainingRequirement requirement,
    Instant createdAt,
    Instant updatedAt) {}
