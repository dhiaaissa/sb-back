package com.inspark.sabeel.profilling.infrastructure.dto.response;

import java.util.UUID;

public record EducationResponseDTO(
        UUID id,
        String level_of_education,
        String type_of_education
) {
}
