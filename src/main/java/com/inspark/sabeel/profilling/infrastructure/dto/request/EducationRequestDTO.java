package com.inspark.sabeel.profilling.infrastructure.dto.request;

import jakarta.annotation.Nullable;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record EducationRequestDTO(
        @NotNull(message = "Level of education is required")
        @NotBlank(message = "Level of education is required")
        String levelOfEducation,

        @NotNull(message = "type of education is required")
        @NotBlank(message = "type of education is required")
        String typeOfEducation
) {
}
