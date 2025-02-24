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
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserProfileService implements UserProfileUseCases {
    private final UserProfileRepositoryPort userProfileRepositoryPort;

    @Override
    public List<Education> saveEducations(List<Education> educations, UUID userId) {
        userProfileRepositoryPort.saveEducation(educations);
        return educations;
    }

    @Override
    public List<Training> saveTrainings(List<Training> trainings, UUID userId) {
        userProfileRepositoryPort.saveTraining(trainings);
        return trainings;
    }

    @Override
    public UserConstraints saveUserConstraints(UserConstraints userConstraints, UUID userId) {
        userProfileRepositoryPort.saveUserConstraint(userConstraints);
        return userConstraints;
    }

    @Override
    public List<WorkExperience> saveWorkExperiences(List<WorkExperience> workExperiences, UUID userId) {
        userProfileRepositoryPort.saveWorkExperience(workExperiences);
        return workExperiences;
    }
}