package com.inspark.sabeel.partners.infrastructure.dto.request.resources;

import com.inspark.sabeel.partners.domain.enums.resources.PsychologicalSupportType;
import jakarta.annotation.Nullable;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.UUID;

public record AddPsychologicalSupportDto(
        @Nullable UUID id,
        @NotBlank(message = "Name should not be blank")
                @NotNull(message = "Name should not be null")
                @Size(max = 100, message = "Name should not exceed 100 characters")
                String name,
        @NotBlank(message = "Description should not be blank")
                @NotNull(message = "Description should not be null")
                @Size(max = 255, message = "Description should not exceed 255 characters")
                String description,
        @NotNull(message = "Partner ID should not be null") UUID partnerId,
        @NotBlank(message = "City should not be blank")
                @Size(max = 100, message = "City should not exceed 100 characters")
                String city,
        @NotNull(message = "Type should not be null") PsychologicalSupportType type,
        @Nullable String offeredServices,
        @Nullable String target,
        @Nullable String accessMode,
        @Nullable String trackingType,
        @Nullable String duration,
        @Nullable String responsible) {}
