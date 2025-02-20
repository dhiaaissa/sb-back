package com.inspark.sabeel.profilling.infrastructure.controller;

import com.inspark.sabeel.profilling.domain.model.Education;
import com.inspark.sabeel.profilling.domain.model.Training;
import com.inspark.sabeel.profilling.domain.model.UserConstraints;
import com.inspark.sabeel.profilling.domain.model.WorkExperience;
import com.inspark.sabeel.profilling.domain.port.input.UserProfileServicePort;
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
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class UserProfileController {
    private final UserProfileServicePort userProfileServicePort;
    private final UserProfileMapper userProfileMapper;

    @PostMapping("/upload/education")
    public List<EducationResponseDTO> uploadEducations(@RequestBody List<EducationRequestDTO> educationRequestDTOs, @RequestParam UUID userId) {
        List<Education> educations = userProfileServicePort.saveEducations(educationRequestDTOs, userId);
        return educations.stream().map(userProfileMapper::toEducationResponseDTO).collect(Collectors.toList());
    }

    @PostMapping("/upload/training")
    public List<TrainingResponseDTO> uploadTrainings(@RequestBody List<TrainingRequestDTO> trainingRequestDTOs, @RequestParam UUID userId) {
        List<Training> trainings = userProfileServicePort.saveTrainings(trainingRequestDTOs, userId);
        return trainings.stream().map(userProfileMapper::toTrainingResponseDTO).collect(Collectors.toList());
    }

    @PostMapping("/upload/userconstraints")
    public UserConstraintsResponseDTO uploadUserConstraints(@RequestBody UserConstraintsRequestDTO userConstraintsRequestDTO, @RequestParam UUID userId) {
        UserConstraints userConstraints = userProfileServicePort.saveUserConstraints(userConstraintsRequestDTO, userId);
        return userProfileMapper.toUserConstraintsResponseDTO(userConstraints);
    }

    @PostMapping("/upload/workexperience")
    public List<WorkExperienceResponseDTO> uploadWorkExperiences(@RequestBody List<WorkExperienceRequestDTO> workExperienceRequestDTOs, @RequestParam UUID userId) {
        List<WorkExperience> workExperiences = userProfileServicePort.saveWorkExperiences(workExperienceRequestDTOs, userId);
        return workExperiences.stream().map(userProfileMapper::toWorkExperienceResponseDTO).collect(Collectors.toList());
    }
}