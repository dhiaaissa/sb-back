package com.inspark.sabeel.profilling.infrastructure.dto.request;

import jakarta.validation.constraints.NotNull;

public record TrainingRequestDTO(
        @NotNull(message = "Has training is required") Boolean hasTraining,
        String trainingName,
        String obtainedTrainingLevel,
        @NotNull(message = "Has desired training is required") Boolean hasDesiredTraining,
        String desiredTrainingName) {}
