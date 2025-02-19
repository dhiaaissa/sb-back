package com.inspark.sabeel.profilling.infrastructure.dto.request;

public record UserConstraintsRequestDTO(
        String constraints_type,
        String availability_type
) {
}