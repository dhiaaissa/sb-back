package com.inspark.sabeel.profilling.domain.service;

import com.inspark.sabeel.profilling.domain.model.Education;
import com.inspark.sabeel.profilling.domain.model.Training;
import com.inspark.sabeel.profilling.domain.model.UserConstraints;
import com.inspark.sabeel.profilling.domain.model.WorkExperience;
import com.inspark.sabeel.profilling.domain.port.input.UserProfileUseCases;
import com.inspark.sabeel.profilling.domain.port.output.UserProfileRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserProfileService implements UserProfileUseCases {
    private final UserProfileRepositoryPort userProfileRepositoryPort;

    @Override
    public List<Education> saveEducations(List<Education> educations, UUID userId) {
        return userProfileRepositoryPort.saveEducation(educations);
    }

    @Override
    public List<Training> saveTrainings(List<Training> trainings, UUID userId) {
        return userProfileRepositoryPort.saveTraining(trainings);
    }

    @Override
    public UserConstraints saveUserConstraints(UserConstraints userConstraints, UUID userId) {
        return userProfileRepositoryPort.saveUserConstraint(userConstraints);
    }

    @Override
    public List<WorkExperience> saveWorkExperiences(List<WorkExperience> workExperiences, UUID userId) {
        return userProfileRepositoryPort.saveWorkExperience(workExperiences);
    }

    @Override
    public List<Education> modifyEducations(List<Education> educations, UUID userId) {
        List<Education> existingEducations = userProfileRepositoryPort.getEducationsByUserId(userId);
        Map<UUID, Education> existingEducationMap = existingEducations.stream()
                .collect(Collectors.toMap(Education::getId, education -> education));

        List<Education> updatedEducations = educations.stream().map(education -> {
            Education existingEducation = existingEducationMap.get(education.getId());
            if (existingEducation != null) {
                existingEducation.setLevelOfEducation(education.getLevelOfEducation());
                existingEducation.setTypeOfEducation(education.getTypeOfEducation());
                return existingEducation;
            } else {
                education.setUserId(userId);
                return education;
            }
        }).collect(Collectors.toList());

        return userProfileRepositoryPort.saveEducation(updatedEducations);
    }

    @Override
    public List<Training> modifyTrainings(List<Training> trainings, UUID userId) {
        List<Training> existingTrainings = userProfileRepositoryPort.getTrainingsByUserId(userId);
        Map<UUID, Training> existingTrainingMap = existingTrainings.stream()
                .collect(Collectors.toMap(Training::getId, training -> training));

        List<Training> updatedTrainings = trainings.stream().map(training -> {
            Training existingTraining = existingTrainingMap.get(training.getId());
            if (existingTraining != null) {
                existingTraining.setHasTraining(training.getHasTraining());
                existingTraining.setTrainingName(training.getTrainingName());
                existingTraining.setHasDesiredTraining(training.getHasDesiredTraining());
                existingTraining.setDesiredTrainingName(training.getDesiredTrainingName());
                return existingTraining;
            } else {
                training.setUserId(userId);
                return training;
            }
        }).collect(Collectors.toList());

        return userProfileRepositoryPort.saveTraining(updatedTrainings);
    }

    @Override
    public UserConstraints modifyUserConstraints(UserConstraints userConstraints, UUID userId) {
        UserConstraints existingUserConstraints = userProfileRepositoryPort.getUserConstraintsByUserId(userId);

        if (existingUserConstraints != null) {
            existingUserConstraints.setConstraintsType(userConstraints.getConstraintsType());
            existingUserConstraints.setAvailabilityType(userConstraints.getAvailabilityType());
            return userProfileRepositoryPort.saveUserConstraint(existingUserConstraints);
        } else {
            userConstraints.setUserId(userId);
            return userProfileRepositoryPort.saveUserConstraint(userConstraints);
        }
    }

    @Override
    public List<WorkExperience> modifyWorkExperiences(List<WorkExperience> workExperiences, UUID userId) {
        List<WorkExperience> existingWorkExperiences = userProfileRepositoryPort.getWorkExperiencesByUserId(userId);
        Map<UUID, WorkExperience> existingWorkExperienceMap = existingWorkExperiences.stream()
                .collect(Collectors.toMap(WorkExperience::getId, workExperience -> workExperience));

        List<WorkExperience> updatedWorkExperiences = workExperiences.stream().map(workExperience -> {
            WorkExperience existingWorkExperience = existingWorkExperienceMap.get(workExperience.getId());
            if (existingWorkExperience != null) {
                existingWorkExperience.setHasWorkExperience(workExperience.getHasWorkExperience());
                existingWorkExperience.setWorkCategory(workExperience.getWorkCategory());
                existingWorkExperience.setStartYear(workExperience.getStartYear());
                existingWorkExperience.setEndYear(workExperience.getEndYear());
                existingWorkExperience.setHasRelatedWorkTraining(workExperience.getHasRelatedWorkTraining());
                existingWorkExperience.setRelatedWorkTraining(workExperience.getRelatedWorkTraining());
                return existingWorkExperience;
            } else {
                workExperience.setUserId(userId);
                return workExperience;
            }
        }).collect(Collectors.toList());

        return userProfileRepositoryPort.saveWorkExperience(updatedWorkExperiences);
    }
}