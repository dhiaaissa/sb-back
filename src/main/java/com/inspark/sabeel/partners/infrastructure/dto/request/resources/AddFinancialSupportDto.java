package com.inspark.sabeel.partners.infrastructure.dto.request.resources;

import com.inspark.sabeel.partners.domain.enums.resources.FinancialSupportType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.util.UUID;

public record AddFinancialSupportDto(
    @NotBlank @Size(max = 100) String name,
    @Size(max = 255) String description,
    UUID partnerId,
    @NotNull FinancialSupportType type,
    @NotNull LocalDate startDate,
    @NotNull LocalDate endDate,
    @NotNull String link) {}
