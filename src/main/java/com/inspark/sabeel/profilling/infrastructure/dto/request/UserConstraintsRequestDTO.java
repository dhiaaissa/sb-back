package com.inspark.sabeel.profilling.infrastructure.dto.request;

public record UserConstraintsRequestDTO(
        String constraintsType,
        String availabilityType
) {
}