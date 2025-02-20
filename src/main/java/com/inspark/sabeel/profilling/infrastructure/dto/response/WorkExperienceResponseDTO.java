package com.inspark.sabeel.profilling.infrastructure.dto.response;

import java.time.LocalDateTime;

public record WorkExperienceResponseDTO(
        Boolean has_work_experience,
        String work_category,
        LocalDateTime start_year,
        LocalDateTime end_year,
        Boolean has_related_work_training,
        String related_work_training
) {
}