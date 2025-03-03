package com.inspark.sabeel.profilling.infrastructure.dto.request;

import com.inspark.sabeel.partners.infrastructure.dto.request.SkillRequestDto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.Set;

public record WorkExperienceRequestDTO(
    @NotNull(message = "Has work experience is required") Boolean hasWorkExperience,
    @NotNull(message = "Work category is required") @NotBlank(message = "Work category is required")
        String workCategory,
    @NotNull(message = "Start year is required") LocalDateTime startYear,
    @NotNull(message = "End year is required") LocalDateTime endYear,
    @NotNull(message = "Has related work training is required") Boolean hasRelatedWorkTraining,
    Set<SkillRequestDto> skills,
    @NotNull(message = "Related work training is required")
        @NotBlank(message = "Related work training is required")
        String relatedWorkTraining) {}
