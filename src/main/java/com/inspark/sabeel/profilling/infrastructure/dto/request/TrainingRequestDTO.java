package com.inspark.sabeel.profilling.infrastructure.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record TrainingRequestDTO(
        @NotNull(message = "Has training is required")
        Boolean hasTraining,

        @NotNull(message = "Training name is required")
        @NotBlank(message = "Training name is required")
        String trainingName,

        @NotNull(message = "Has desired training is required")
        Boolean hasDesiredTraining,

        @NotNull(message = "Desired training name is required")
        @NotBlank(message = "Desired training name is required")
        String desiredTrainingName
) {
}