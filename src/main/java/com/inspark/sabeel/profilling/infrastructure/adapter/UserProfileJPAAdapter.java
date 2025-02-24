package com.inspark.sabeel.profilling.infrastructure.adapter;

import com.inspark.sabeel.profilling.domain.model.Education;
import com.inspark.sabeel.profilling.domain.model.Training;
import com.inspark.sabeel.profilling.domain.model.UserConstraints;
import com.inspark.sabeel.profilling.domain.model.WorkExperience;
import com.inspark.sabeel.profilling.domain.port.output.UserProfileRepositoryPort;
import com.inspark.sabeel.profilling.infrastructure.entity.EducationEntity;
import com.inspark.sabeel.profilling.infrastructure.entity.TrainingEntity;
import com.inspark.sabeel.profilling.infrastructure.entity.UserConstraintsEntity;
import com.inspark.sabeel.profilling.infrastructure.entity.WorkExperienceEntity;
import com.inspark.sabeel.profilling.infrastructure.mapper.UserProfileMapper;
import com.inspark.sabeel.profilling.infrastructure.repository.EducationRepository;
import com.inspark.sabeel.profilling.infrastructure.repository.TrainingRepository;
import com.inspark.sabeel.profilling.infrastructure.repository.UserConstraintsRepository;
import com.inspark.sabeel.profilling.infrastructure.repository.WorkExperienceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Component
public class UserProfileJPAAdapter implements UserProfileRepositoryPort {
    private final EducationRepository educationRepository;
    private final TrainingRepository trainingRepository;
    private final UserConstraintsRepository userConstraintsRepository;
    private final WorkExperienceRepository workExperienceRepository;
    private final UserProfileMapper userProfileMapper;

    @Override
    public List<Education> saveEducation(List<Education> education) {
        List<EducationEntity> educationEntities = education.stream()
                .map(userProfileMapper::toEducationEntity)
                .collect(Collectors.toList());
        educationRepository.saveAll(educationEntities);
        return education;
    }

    @Override
    public List<Training> saveTraining(List<Training> training) {
        List<TrainingEntity> trainingEntities = training.stream()
                .map(userProfileMapper::toTrainingEntity)
                .collect(Collectors.toList());
        trainingRepository.saveAll(trainingEntities);
        return training;
    }

    @Override
    public UserConstraints saveUserConstraint(UserConstraints userConstraints) {
        UserConstraintsEntity userConstraintsEntity = userProfileMapper.toUserConstraintsEntity(userConstraints);
        userConstraintsRepository.save(userConstraintsEntity);
        return userConstraints;
    }

    @Override
    public List<WorkExperience> saveWorkExperience(List<WorkExperience> workExperiences) {
        List<WorkExperienceEntity> workExperienceEntities = workExperiences.stream()
                .map(userProfileMapper::toWorkExperienceEntity)
                .collect(Collectors.toList());
        workExperienceRepository.saveAll(workExperienceEntities);
        return workExperiences;
    }

    @Override
    public List<Education> getEducationsByUserId(UUID userId) {
        List<EducationEntity> educationEntities = educationRepository.findByUserId(userId);
        return educationEntities.stream()
                .map(userProfileMapper::toEducation)
                .collect(Collectors.toList());
    }

    @Override
    public List<Training> getTrainingsByUserId(UUID userId) {
        List<TrainingEntity> trainingEntities = trainingRepository.findByUserId(userId);
        return trainingEntities.stream()
                .map(userProfileMapper::toTraining)
                .collect(Collectors.toList());
    }

    @Override
    public UserConstraints getUserConstraintsByUserId(UUID userId) {
        UserConstraintsEntity userConstraintsEntity = userConstraintsRepository.findByUserId(userId);
        return userProfileMapper.toUserConstraints(userConstraintsEntity);
    }

    @Override
    public List<WorkExperience> getWorkExperiencesByUserId(UUID userId) {
        List<WorkExperienceEntity> workExperienceEntities = workExperienceRepository.findByUserId(userId);
        return workExperienceEntities.stream()
                .map(userProfileMapper::toWorkExperience)
                .collect(Collectors.toList());
    }
}