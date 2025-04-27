package com.inspark.sabeel.partners.infrastructure.dto.response;

import com.inspark.sabeel.partners.domain.enums.AudienceType;
import com.inspark.sabeel.partners.domain.enums.OpportunityType;
import com.inspark.sabeel.partners.domain.enums.TrainingCost;
import com.inspark.sabeel.partners.domain.enums.TrainingRequirement;
import com.inspark.sabeel.shared.entity.Location;
import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

public record TrainingDto(
        UUID id,
        PartnerForOpportunityDto partner,
        String title,
        String description,
        String domain,
        OpportunityType type,
        AudienceType targetAudience,
        LocalDate startDate,
        Integer durationInDays,
        TrainingCost cost,
        Location location,
        Integer score,
        String villageName,
		Boolean isFavorite,
        TrainingRequirement requirement,
        Instant createdAt,
        Instant updatedAt) {}
