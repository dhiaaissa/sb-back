package com.inspark.sabeel.profilling.infrastructure.dto.response;

import java.util.List;
import java.util.UUID;

public record UserProfileResponseDTO(
        UUID id,
        List<EducationResponseDTO> educations,
        List<TrainingResponseDTO> trainings,
        UserConstraintsResponseDTO userConstraints,
        List<WorkExperienceResponseDTO> workExperiences
) {
}