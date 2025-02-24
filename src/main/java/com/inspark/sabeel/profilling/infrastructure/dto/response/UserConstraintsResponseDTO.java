package com.inspark.sabeel.profilling.infrastructure.dto.response;

public record UserConstraintsResponseDTO(
        String constraintsType,
        String availabilityType
) {
}