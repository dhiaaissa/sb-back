package com.inspark.sabeel.partners.infrastructure.dto.request.resources;

import com.inspark.sabeel.shared.entity.Location;
import jakarta.annotation.Nullable;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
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
        @NotNull LocalDate date,
        @NotNull int duration,
        @NotNull String target,
        @NotNull String responsible,
        @NotNull Location location) {}
