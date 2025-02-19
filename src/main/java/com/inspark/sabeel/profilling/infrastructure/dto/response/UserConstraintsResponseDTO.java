package com.inspark.sabeel.profilling.infrastructure.dto.response;

import java.util.UUID;

public record UserConstraintsResponseDTO(
        UUID id,
        String constraints_type,
        String availability_type
) {
}