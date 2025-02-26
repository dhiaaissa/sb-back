package com.inspark.sabeel.profilling.infrastructure.dto.request;

import jakarta.annotation.Nullable;

import java.util.UUID;

public record EducationRequestDTO(
        String levelOfEducation,
        String typeOfEducation
) {
}
