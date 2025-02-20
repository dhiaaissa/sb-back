package com.inspark.sabeel.profilling.infrastructure.dto.response;

public record UserConstraintsResponseDTO(
        String constraints_type,
        String availability_type
) {
}