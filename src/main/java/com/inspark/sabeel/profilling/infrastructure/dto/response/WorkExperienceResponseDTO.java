package com.inspark.sabeel.profilling.infrastructure.dto.response;

import java.time.LocalDateTime;
import java.util.UUID;

public record WorkExperienceResponseDTO(
        UUID id,
        Boolean hasWorkExperience,
        String workCategory,
        LocalDateTime startYear,
        LocalDateTime endYear,
        Boolean hasRelatedWorkTraining,
        String relatedWorkTraining
) {
}