package com.inspark.sabeel.profilling.infrastructure.dto.response;

import java.time.LocalDateTime;

public record WorkExperienceResponseDTO(
        Boolean hasWorkExperience,
        String workCategory,
        LocalDateTime startYear,
        LocalDateTime endYear,
        Boolean hasRelatedWorkTraining,
        String relatedWorkTraining
) {
}