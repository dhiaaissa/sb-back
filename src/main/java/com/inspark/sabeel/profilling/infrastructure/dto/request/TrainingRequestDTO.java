package com.inspark.sabeel.profilling.infrastructure.dto.request;

public record TrainingRequestDTO(
        Boolean has_training,
        String training_name,
        Boolean has_desired_formation,
        String desired_formation_name
) {
}