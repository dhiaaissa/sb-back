package com.inspark.sabeel.profilling.infrastructure.dto.response;

import java.util.UUID;

public record TrainingResponseDTO(
        UUID id,
        Boolean hasTraining,
        String trainingName,
        String obtainedTrainingLevel,
        Boolean hasDesiredTraining,
        String desiredTrainingName) {}
