package com.inspark.sabeel.profilling.infrastructure.mapper;

import com.inspark.sabeel.profilling.domain.model.Education;
import com.inspark.sabeel.profilling.domain.model.Training;
import com.inspark.sabeel.profilling.domain.model.UserConstraints;
import com.inspark.sabeel.profilling.domain.model.WorkExperience;
import com.inspark.sabeel.profilling.infrastructure.dto.request.EducationRequestDTO;
import com.inspark.sabeel.profilling.infrastructure.dto.request.TrainingRequestDTO;
import com.inspark.sabeel.profilling.infrastructure.dto.request.UserConstraintsRequestDTO;
import com.inspark.sabeel.profilling.infrastructure.dto.request.WorkExperienceRequestDTO;
import com.inspark.sabeel.profilling.infrastructure.dto.response.*;
import com.inspark.sabeel.profilling.infrastructure.entity.EducationEntity;
import com.inspark.sabeel.profilling.infrastructure.entity.TrainingEntity;
import com.inspark.sabeel.profilling.infrastructure.entity.UserConstraintsEntity;
import com.inspark.sabeel.profilling.infrastructure.entity.WorkExperienceEntity;
import org.mapstruct.Mapper;

import java.util.List;
import java.util.UUID;

@Mapper(componentModel = "spring")
public interface UserProfileMapper {
    EducationEntity toEducationEntity(Education education);

    TrainingEntity toTrainingEntity(Training training);

    UserConstraintsEntity toUserConstraintsEntity(UserConstraints userConstraints);

    WorkExperienceEntity toWorkExperienceEntity(WorkExperience workExperience);

    // Add reverse mappings if needed
    Education toEducation(EducationEntity educationEntity);

    Training toTraining(TrainingEntity trainingEntity);

    UserConstraints toUserConstraints(UserConstraintsEntity userConstraintsEntity);

    WorkExperience toWorkExperience(WorkExperienceEntity workExperienceEntity);

    // Additional mappings for request and response DTOs
    Education toEducation(EducationRequestDTO educationRequestDTO, UUID userId);

    Training toTraining(TrainingRequestDTO trainingRequestDTO, UUID userId);

    UserConstraints toUserConstraints(UserConstraintsRequestDTO userConstraintsRequestDTO, UUID userId);

    WorkExperience toWorkExperience(WorkExperienceRequestDTO workExperienceRequestDTO, UUID userId);

    EducationResponseDTO toEducationResponseDTO(Education education);

    TrainingResponseDTO toTrainingResponseDTO(Training training);

    UserConstraintsResponseDTO toUserConstraintsResponseDTO(UserConstraints userConstraints);

    WorkExperienceResponseDTO toWorkExperienceResponseDTO(WorkExperience workExperience);

    UserProfileResponseDTO toUserProfileResponseDTO(
            UUID userId,
            List<Education> educations,
            List<Training> trainings,
            UserConstraints userConstraints,
            List<WorkExperience> workExperiences
    );
}