package com.inspark.sabeel.partners.infrastructure.dto.request.resources;

import com.inspark.sabeel.partners.domain.enums.resources.FinancialSupportType;
import jakarta.annotation.Nullable;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.util.UUID;

public record AddFinancialSupportDto(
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
        @NotNull(message = "Type should not be null") FinancialSupportType type,
        @NotNull(message = "Start date should not be null") LocalDate startDate,
        @NotNull(message = "End date should not be null") LocalDate endDate,
        @Pattern(regexp = "^(http|https)://.*$", message = "Invalid URL") String link) {}
