package com.inspark.sabeel.profilling.infrastructure.dto.request;

import com.inspark.sabeel.partners.infrastructure.dto.request.SkillRequestDto;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.Set;

public record WorkExperienceRequestDTO(
        @NotNull(message = "Has work experience is required") Boolean hasWorkExperience,
        String workCategory,
        LocalDateTime startYear,
        LocalDateTime endYear,
        Boolean hasRelatedWorkTraining,
        Set<SkillRequestDto> skills,
        String relatedWorkTraining) {}
