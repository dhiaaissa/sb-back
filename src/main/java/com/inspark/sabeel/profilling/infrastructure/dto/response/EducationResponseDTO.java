package com.inspark.sabeel.profilling.infrastructure.dto.response;

import java.util.UUID;

public record EducationResponseDTO(
        UUID id,
        String levelOfEducation,
        String typeOfEducation
) {
}
