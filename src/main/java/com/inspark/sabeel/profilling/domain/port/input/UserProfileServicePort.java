package com.inspark.sabeel.profilling.domain.port.input;

import com.inspark.sabeel.profilling.domain.model.Education;
import com.inspark.sabeel.profilling.domain.model.Training;
import com.inspark.sabeel.profilling.domain.model.UserConstraints;
import com.inspark.sabeel.profilling.domain.model.WorkExperience;
import com.inspark.sabeel.profilling.infrastructure.dto.request.EducationRequestDTO;
import com.inspark.sabeel.profilling.infrastructure.dto.request.TrainingRequestDTO;
import com.inspark.sabeel.profilling.infrastructure.dto.request.UserConstraintsRequestDTO;
import com.inspark.sabeel.profilling.infrastructure.dto.request.WorkExperienceRequestDTO;

import java.util.List;
import java.util.UUID;

public interface UserProfileServicePort {


    List<Education> saveEducations(List<EducationRequestDTO> educationRequestDTOs, UUID userId);

    List<Training> saveTrainings(List<TrainingRequestDTO> trainingRequestDTOs, UUID userId);

    UserConstraints saveUserConstraints(UserConstraintsRequestDTO userConstraintsRequestDTO, UUID userId);

    List<WorkExperience> saveWorkExperiences(List<WorkExperienceRequestDTO> workExperienceRequestDTOs, UUID userId);
}