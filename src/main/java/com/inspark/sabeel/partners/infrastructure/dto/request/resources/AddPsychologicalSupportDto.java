package com.inspark.sabeel.partners.infrastructure.dto.request.resources;

import com.inspark.sabeel.partners.domain.enums.PsychologicalSupportTag;
import com.inspark.sabeel.shared.entity.Location;
import com.inspark.sabeel.shared.validators.NotEmptyCollection;
import jakarta.annotation.Nullable;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.util.Set;
import java.util.UUID;

public record AddPsychologicalSupportDto(
        @Nullable UUID id,
        @NotBlank(message = "Name should not be blank")
                @NotNull(message = "Name should not be null")
                @Size(max = 100, message = "Name should not exceed 100 characters")
                String name,
        @NotNull(message = "Partner ID should not be null") UUID partnerId,
        @Pattern(regexp = "^(http|https)://.*$", message = "Invalid URL") String link,
        @NotBlank(message = "City should not be blank")
                @Size(max = 100, message = "City should not exceed 100 characters")
                String resourceCity,
        @NotNull(message = "Date should not be null") LocalDate date,
        @NotNull(message = "Duration should not be null") int duration,
        @NotNull(message = "Target should not be null") String target,
        @NotNull(message = "Responsible should not be null") String responsible,
        @NotNull(message = "Location should not be null") Location location,
        @NotEmptyCollection Set<PsychologicalSupportTag> tags,
		Boolean isFavorite,
		Integer score) {}
