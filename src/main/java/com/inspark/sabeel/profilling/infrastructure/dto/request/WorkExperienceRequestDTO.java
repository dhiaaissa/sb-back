package com.inspark.sabeel.profilling.infrastructure.dto.request;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

public record WorkExperienceRequestDTO(
        @NotNull(message = "Has work experience is required")
        Boolean hasWorkExperience,

        String workCategory,
        LocalDateTime startYear,
        LocalDateTime endYear,
        Boolean hasRelatedWorkTraining,
        String relatedWorkTraining
) {
}