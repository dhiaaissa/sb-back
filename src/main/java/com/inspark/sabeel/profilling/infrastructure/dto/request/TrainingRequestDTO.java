package com.inspark.sabeel.profilling.infrastructure.dto.request;

public record TrainingRequestDTO(
        Boolean hasTraining,
        String trainingName,
        Boolean hasDesiredTraining,
        String desiredTrainingName
) {
}