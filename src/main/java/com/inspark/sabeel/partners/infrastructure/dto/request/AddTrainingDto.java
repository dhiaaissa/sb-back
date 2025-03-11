package com.inspark.sabeel.partners.infrastructure.dto.request;

import com.inspark.sabeel.partners.domain.enums.AudienceType;
import com.inspark.sabeel.partners.domain.enums.TrainingCost;
import com.inspark.sabeel.partners.domain.enums.TrainingRequirement;
import com.inspark.sabeel.shared.entity.Location;
import jakarta.annotation.Nullable;
import java.time.LocalDate;
import java.util.UUID;

public record AddTrainingDto(
        @Nullable UUID id,
        String title,
        String description,
        String domain,
        AudienceType targetAudience,
        String villageName,
        Location location,
        Integer score,
        TrainingCost cost,
        LocalDate startDate,
        Integer durationInDays,
        TrainingRequirement requirement) {}
