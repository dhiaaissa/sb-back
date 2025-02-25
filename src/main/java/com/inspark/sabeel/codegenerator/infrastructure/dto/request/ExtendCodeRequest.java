package com.inspark.sabeel.codegenerator.infrastructure.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

import java.util.UUID;

public record ExtendCodeRequest(
    @NotEmpty @NotBlank UUID codeId, @Min(1) Short validityPeriodInMonths) {}
