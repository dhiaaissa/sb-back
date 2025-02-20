package com.inspark.sabeel.profilling.infrastructure.dto.request;

import java.time.LocalDateTime;

public record WorkExperienceRequestDTO(
        Boolean hasWorkExperience,
        String workCategory,
        LocalDateTime startYear,
        LocalDateTime endYear,
        Boolean hasRelatedWorkTraining,
        String relatedWorkTraining
) {
}
