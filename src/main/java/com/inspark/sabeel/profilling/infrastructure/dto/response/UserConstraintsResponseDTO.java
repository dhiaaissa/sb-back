package com.inspark.sabeel.profilling.infrastructure.dto.response;

import java.util.UUID;

public record UserConstraintsResponseDTO(
        UUID id,
        String constraintsType,
        String availabilityType
) {
}