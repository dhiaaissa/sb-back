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
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Component
public class UserProfileAdapter implements UserProfileRepositoryPort {
    private final EducationRepository educationRepository;
    private final TrainingRepository trainingRepository;
    private final UserConstraintsRepository userConstraintsRepository;
    private final WorkExperienceRepository workExperienceRepository;
    private final UserProfileMapper userProfileMapper;

    @Override
    public void saveEducation(List<Education> education) {
        List<EducationEntity> educationEntities = education.stream()
                .map(userProfileMapper::toEducationEntity)
                .collect(Collectors.toList());
        educationRepository.saveAll(educationEntities);
    }

    @Override
    public void saveTraining(List<Training> training) {
        List<TrainingEntity> trainingEntities = training.stream()
                .map(userProfileMapper::toTrainingEntity)
                .collect(Collectors.toList());
        trainingRepository.saveAll(trainingEntities);
    }

    @Override
    public void saveUserConstraint(UserConstraints userConstraints) {
        UserConstraintsEntity userConstraintsEntity = userProfileMapper.toUserConstraintsEntity(userConstraints);
        userConstraintsRepository.save(userConstraintsEntity);
    }

    @Override
    public void saveWorkExperience(List<WorkExperience> workExperiences) {
        List<WorkExperienceEntity> workExperienceEntities = workExperiences.stream()
                .map(userProfileMapper::toWorkExperienceEntity)
                .collect(Collectors.toList());
        workExperienceRepository.saveAll(workExperienceEntities);
    }
}