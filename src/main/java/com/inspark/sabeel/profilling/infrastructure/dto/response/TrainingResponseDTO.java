package com.inspark.sabeel.profilling.infrastructure.dto.response;

import java.util.UUID;

public record TrainingResponseDTO(
        UUID id,
        Boolean has_training,
        String training_name,
        Boolean has_desired_training,
        String desired_training_name
) {
}