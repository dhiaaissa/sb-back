package com.inspark.sabeel.profilling.domain.service;

import com.inspark.sabeel.profilling.domain.port.input.UserProfileServicePort;
import com.inspark.sabeel.profilling.domain.port.output.UserProfileRepositoryPort;
import com.inspark.sabeel.profilling.infrastructure.dto.request.UserProfileRequestDTO;
import com.inspark.sabeel.profilling.infrastructure.dto.response.UserProfileResponseDTO;
import com.inspark.sabeel.profilling.infrastructure.mapper.UserProfileMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class UserProfileManagement implements UserProfileServicePort {
    private final UserProfileRepositoryPort userProfileRepositoryPort;
    private final UserProfileMapper userProfileMapper;

    @Override
    public UserProfileResponseDTO saveUserProfile(UserProfileRequestDTO userProfileRequestDTO) {
        // Convert request DTO to domain models
        var userId = userProfileRequestDTO.userId();
        var educations = userProfileRequestDTO.educations().stream()
                .map(userProfileMapper::toEducation)
                .collect(Collectors.toList());
        var trainings = userProfileRequestDTO.trainings().stream()
                .map(userProfileMapper::toTraining)
                .collect(Collectors.toList());
        var userConstraints = userProfileMapper.toUserConstraints(userProfileRequestDTO.userConstraints());
        var workExperiences = userProfileRequestDTO.workExperiences().stream()
                .map(userProfileMapper::toWorkExperience)
                .collect(Collectors.toList());

        // Save the data using the repository port
        userProfileRepositoryPort.saveEducation(educations);
        userProfileRepositoryPort.saveTraining(trainings);
        userProfileRepositoryPort.saveUserConstraint(userConstraints);
        userProfileRepositoryPort.saveWorkExperience(workExperiences);

        // Convert domain models back to response DTO
        return userProfileMapper.toUserProfileResponseDTO(
                userId,
                educations,
                trainings,
                userConstraints,
                workExperiences
        );
    }
}