package com.inspark.sabeel.profilling.infrastructure.dto.request;

import java.time.LocalDateTime;

public record WorkExperienceRequestDTO(
        Boolean has_work_experience,
        String work_category,
        LocalDateTime start_year,
        LocalDateTime end_year,
        Boolean has_related_work_training,
        String related_work_training
) {
}
