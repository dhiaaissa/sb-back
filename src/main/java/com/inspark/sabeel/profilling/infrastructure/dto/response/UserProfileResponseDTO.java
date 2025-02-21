package com.inspark.sabeel.profilling.infrastructure.dto.response;

import java.util.List;

public record UserProfileResponseDTO(
        List<EducationResponseDTO> educations,
        List<TrainingResponseDTO> trainings,
        UserConstraintsResponseDTO userConstraints,
        List<WorkExperienceResponseDTO> workExperiences
) {
}