package com.inspark.sabeel.codegenerator.infrastructure.dto.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record GenerateRequest(
    @NotNull @Min(1) @Max(24) Short validityPeriodInMonths,
    @NotNull @Min(1) @Max(100) Integer amount) {}
