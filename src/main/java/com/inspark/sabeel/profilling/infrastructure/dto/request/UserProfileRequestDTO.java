package com.inspark.sabeel.profilling.infrastructure.dto.request;

import java.util.List;
import java.util.UUID;

public record UserProfileRequestDTO(
        UUID userId,
        List<EducationRequestDTO> educations,
        List<TrainingRequestDTO> trainings,
        UserConstraintsRequestDTO userConstraints,
        List<WorkExperienceRequestDTO> workExperiences
) {
}