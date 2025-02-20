package com.inspark.sabeel.profilling.infrastructure.dto.response;

public record TrainingResponseDTO(
        Boolean has_training,
        String training_name,
        Boolean has_desired_training,
        String desired_training_name
) {
}