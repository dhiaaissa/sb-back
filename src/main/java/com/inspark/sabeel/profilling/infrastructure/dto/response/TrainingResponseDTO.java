package com.inspark.sabeel.profilling.infrastructure.dto.response;

public record TrainingResponseDTO(
        Boolean hasTraining,
        String trainingName,
        Boolean hasDesiredTraining,
        String desiredTrainingName
) {
}