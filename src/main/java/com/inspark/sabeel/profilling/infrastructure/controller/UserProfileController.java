package com.inspark.sabeel.profilling.infrastructure.controller;

import com.inspark.sabeel.profilling.domain.model.Education;
import com.inspark.sabeel.profilling.domain.model.Training;
import com.inspark.sabeel.profilling.domain.model.UserConstraints;
import com.inspark.sabeel.profilling.domain.model.WorkExperience;
import com.inspark.sabeel.profilling.domain.port.input.UserProfileUseCases;
import com.inspark.sabeel.profilling.infrastructure.dto.request.EducationRequestDTO;
import com.inspark.sabeel.profilling.infrastructure.dto.request.TrainingRequestDTO;
import com.inspark.sabeel.profilling.infrastructure.dto.request.UserConstraintsRequestDTO;
import com.inspark.sabeel.profilling.infrastructure.dto.request.WorkExperienceRequestDTO;
import com.inspark.sabeel.profilling.infrastructure.dto.response.EducationResponseDTO;
import com.inspark.sabeel.profilling.infrastructure.dto.response.TrainingResponseDTO;
import com.inspark.sabeel.profilling.infrastructure.dto.response.UserConstraintsResponseDTO;
import com.inspark.sabeel.profilling.infrastructure.dto.response.WorkExperienceResponseDTO;
import com.inspark.sabeel.profilling.infrastructure.mapper.UserProfileMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/users/profile")
@RequiredArgsConstructor
public class UserProfileController {
    private final UserProfileUseCases userProfileUseCases;
    private final UserProfileMapper userProfileMapper;

    @PostMapping("/education")
    public List<EducationResponseDTO> uploadEducations(@RequestBody List<EducationRequestDTO> educationRequestDTOs, @RequestParam UUID userId) {
        List<Education> educations = educationRequestDTOs.stream()
                .map(dto -> userProfileMapper.toEducation(dto, userId))
                .collect(Collectors.toList());
        List<Education> savedEducations = userProfileUseCases.saveEducations(educations, userId);
        return savedEducations.stream().map(userProfileMapper::toEducationResponseDTO).collect(Collectors.toList());
    }

    @PostMapping("/training")
    public List<TrainingResponseDTO> uploadTrainings(@RequestBody List<TrainingRequestDTO> trainingRequestDTOs, @RequestParam UUID userId) {
        List<Training> trainings = trainingRequestDTOs.stream()
                .map(dto -> userProfileMapper.toTraining(dto, userId))
                .collect(Collectors.toList());
        List<Training> savedTrainings = userProfileUseCases.saveTrainings(trainings, userId);
        return savedTrainings.stream().map(userProfileMapper::toTrainingResponseDTO).collect(Collectors.toList());
    }

    @PostMapping("/userconstraints")
    public UserConstraintsResponseDTO uploadUserConstraints(@RequestBody UserConstraintsRequestDTO userConstraintsRequestDTO, @RequestParam UUID userId) {
        UserConstraints userConstraints = userProfileMapper.toUserConstraints(userConstraintsRequestDTO, userId);
        UserConstraints savedUserConstraints = userProfileUseCases.saveUserConstraints(userConstraints, userId);
        return userProfileMapper.toUserConstraintsResponseDTO(savedUserConstraints);
    }

    @PostMapping("/workexperience")
    public List<WorkExperienceResponseDTO> uploadWorkExperiences(@RequestBody List<WorkExperienceRequestDTO> workExperienceRequestDTOs, @RequestParam UUID userId) {
        List<WorkExperience> workExperiences = workExperienceRequestDTOs.stream()
                .map(dto -> userProfileMapper.toWorkExperience(dto, userId))
                .collect(Collectors.toList());
        List<WorkExperience> savedWorkExperiences = userProfileUseCases.saveWorkExperiences(workExperiences, userId);
        return savedWorkExperiences.stream().map(userProfileMapper::toWorkExperienceResponseDTO).collect(Collectors.toList());
    }
}