package com.inspark.sabeel.partners.infrastructure.dto.request;

import com.inspark.sabeel.partners.domain.enums.AudienceType;
import com.inspark.sabeel.partners.domain.enums.DurationType;
import com.inspark.sabeel.partners.domain.enums.OpportunityType;
import com.inspark.sabeel.partners.domain.enums.TrainingRequirement;

public record AddTrainingDto(
    String title,
    String description,
    String domain,
    OpportunityType type,
    AudienceType targetAudience,
    DurationType duration,
    TrainingRequirement requirement) {}
