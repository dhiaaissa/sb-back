package com.inspark.sabeel.profilling.infrastructure.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record UserConstraintsRequestDTO(
        @NotNull(message = "Constraints type is required")
        @NotBlank(message = "Constraints type is required")
        String constraintsType,

        @NotNull(message = "Availability type is required")
        @NotBlank(message = "Availability type is required")
        String availabilityType
) {
}