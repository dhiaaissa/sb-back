package com.inspark.sabeel.profilling.infrastructure.mapper;

import com.inspark.sabeel.profilling.domain.model.Education;
import com.inspark.sabeel.profilling.domain.model.Training;
import com.inspark.sabeel.profilling.domain.model.UserConstraint;
import com.inspark.sabeel.profilling.domain.model.WorkExperience;
import com.inspark.sabeel.profilling.infrastructure.dto.request.EducationRequestDTO;
import com.inspark.sabeel.profilling.infrastructure.dto.request.TrainingRequestDTO;
import com.inspark.sabeel.profilling.infrastructure.dto.request.UserConstraintsRequestDTO;
import com.inspark.sabeel.profilling.infrastructure.dto.request.WorkExperienceRequestDTO;
import com.inspark.sabeel.profilling.infrastructure.dto.response.*;
import com.inspark.sabeel.profilling.infrastructure.entity.EducationEntity;
import com.inspark.sabeel.profilling.infrastructure.entity.TrainingEntity;
import com.inspark.sabeel.profilling.infrastructure.entity.UserConstraintEntity;
import com.inspark.sabeel.profilling.infrastructure.entity.WorkExperienceEntity;
import java.util.List;
import java.util.UUID;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface UserProfileMapper {
    EducationEntity toEducationEntity(Education education);

    TrainingEntity toTrainingEntity(Training training);

    UserConstraintEntity toUserConstraintEntity(UserConstraint userConstraint);

    WorkExperienceEntity toWorkExperienceEntity(WorkExperience workExperience);

    // Add reverse mappings if needed
    Education toEducation(EducationEntity educationEntity);

    Training toTraining(TrainingEntity trainingEntity);

    UserConstraint toUserConstraint(UserConstraintEntity userConstraintEntity);

    WorkExperience toWorkExperience(WorkExperienceEntity workExperienceEntity);

    // Additional mappings for request and response DTOs
    Education toEducation(EducationRequestDTO educationRequestDTO, UUID userId);

    Training toTraining(TrainingRequestDTO trainingRequestDTO, UUID userId);

    UserConstraint toUserConstraint(UserConstraintsRequestDTO userConstraintsRequestDTO, UUID userId);

    WorkExperience toWorkExperience(WorkExperienceRequestDTO workExperienceRequestDTO, UUID userId);

    EducationResponseDTO toEducationResponseDTO(Education education);

    TrainingResponseDTO toTrainingResponseDTO(Training training);

    UserConstraintsResponseDTO toUserConstraintResponseDTO(UserConstraint userConstraint);

    WorkExperienceResponseDTO toWorkExperienceResponseDTO(WorkExperience workExperience);

    UserProfileResponseDTO toUserProfileResponseDTO(
            UUID userId,
            List<Education> educations,
            List<Training> trainings,
            UserConstraint userConstraint,
            List<WorkExperience> workExperiences
    );

  @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
  EducationEntity partialUpdateEducation(
      EducationEntity education, @MappingTarget EducationEntity educationEntity);

  @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
  WorkExperienceEntity partialUpdateWorkExperience(
      WorkExperienceEntity workExperience,
      @MappingTarget WorkExperienceEntity workExperienceEntity);

  @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
  TrainingEntity partialUpdateTraining(
      TrainingEntity training, @MappingTarget TrainingEntity trainingEntity);

  @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
  UserConstraintEntity partialUpdateUserConstraint(
      UserConstraintEntity userConstraint,
      @MappingTarget UserConstraintEntity userConstraintEntity);
}
