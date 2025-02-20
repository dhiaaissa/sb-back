package com.inspark.sabeel.profilling.domain.service;

import com.inspark.sabeel.profilling.domain.model.Education;
import com.inspark.sabeel.profilling.domain.model.Training;
import com.inspark.sabeel.profilling.domain.model.UserConstraints;
import com.inspark.sabeel.profilling.domain.model.WorkExperience;
import com.inspark.sabeel.profilling.domain.port.input.UserProfileServicePort;
import com.inspark.sabeel.profilling.domain.port.output.UserProfileRepositoryPort;
import com.inspark.sabeel.profilling.infrastructure.dto.request.EducationRequestDTO;
import com.inspark.sabeel.profilling.infrastructure.dto.request.TrainingRequestDTO;
import com.inspark.sabeel.profilling.infrastructure.dto.request.UserConstraintsRequestDTO;
import com.inspark.sabeel.profilling.infrastructure.dto.request.WorkExperienceRequestDTO;
import com.inspark.sabeel.profilling.infrastructure.mapper.UserProfileMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserProfileManagement implements UserProfileServicePort {
    private final UserProfileRepositoryPort userProfileRepositoryPort;
    private final UserProfileMapper userProfileMapper;

    @Override
    public List<Education> saveEducations(List<EducationRequestDTO> educationRequestDTOs, UUID userId) {
        var educations = educationRequestDTOs.stream()
                .map(education -> userProfileMapper.toEducation(education, userId))
                .collect(Collectors.toList());
        userProfileRepositoryPort.saveEducation(educations);
        return educations;
    }

    @Override
    public List<Training> saveTrainings(List<TrainingRequestDTO> trainingRequestDTOs, UUID userId) {
        var trainings = trainingRequestDTOs.stream()
                .map(training -> userProfileMapper.toTraining(training, userId))
                .collect(Collectors.toList());
        userProfileRepositoryPort.saveTraining(trainings);
        return trainings;
    }

    @Override
    public UserConstraints saveUserConstraints(UserConstraintsRequestDTO userConstraintsRequestDTO, UUID userId) {
        var userConstraints = userProfileMapper.toUserConstraints(userConstraintsRequestDTO, userId);
        userProfileRepositoryPort.saveUserConstraint(userConstraints);
        return userConstraints;
    }

    @Override
    public List<WorkExperience> saveWorkExperiences(List<WorkExperienceRequestDTO> workExperienceRequestDTOs, UUID userId) {
        var workExperiences = workExperienceRequestDTOs.stream()
                .map(workExperience -> userProfileMapper.toWorkExperience(workExperience, userId))
                .collect(Collectors.toList());
        userProfileRepositoryPort.saveWorkExperience(workExperiences);
        return workExperiences;
    }


}