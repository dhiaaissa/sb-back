package com.inspark.sabeel.profilling.infrastructure.controller;

import com.inspark.sabeel.profilling.domain.model.Education;
import com.inspark.sabeel.profilling.domain.model.Training;
import com.inspark.sabeel.profilling.domain.model.UserConstraint;
import com.inspark.sabeel.profilling.domain.model.WorkExperience;
import com.inspark.sabeel.profilling.domain.port.input.*;
import com.inspark.sabeel.profilling.infrastructure.dto.request.EducationRequestDTO;
import com.inspark.sabeel.profilling.infrastructure.dto.request.TrainingRequestDTO;
import com.inspark.sabeel.profilling.infrastructure.dto.request.UserConstraintsRequestDTO;
import com.inspark.sabeel.profilling.infrastructure.dto.request.WorkExperienceRequestDTO;
import com.inspark.sabeel.profilling.infrastructure.dto.response.EducationResponseDTO;
import com.inspark.sabeel.profilling.infrastructure.dto.response.TrainingResponseDTO;
import com.inspark.sabeel.profilling.infrastructure.dto.response.UserConstraintsResponseDTO;
import com.inspark.sabeel.profilling.infrastructure.dto.response.WorkExperienceResponseDTO;
import com.inspark.sabeel.profilling.infrastructure.mapper.UserProfileMapper;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/users/profile")
@RequiredArgsConstructor
public class UserProfileController {
    private final EducationUseCases educationUseCases;
    private final TrainingUseCases trainingUseCases;
    private final WorkExperienceUseCases workExperienceUseCases;
    private final UserConstraintUseCases useConstraintUseCases;
    private final UserProfileMapper userProfileMapper;

    @PostMapping("/education")
    @Tag(name = "Education", description = "Operations related to managing user's education")
    public ResponseEntity<EducationResponseDTO> uploadEducations(@Valid @RequestBody EducationRequestDTO educationRequestDTO, @RequestParam UUID userId) {
        Education education = userProfileMapper.toEducation(educationRequestDTO, userId);
        Education savedEducation = educationUseCases.save(education);
        return ResponseEntity.ok(userProfileMapper.toEducationResponseDTO(savedEducation));
    }

    @PutMapping("/education")
    @Tag(name = "Education", description = "Operations related to managing user's education")
    public ResponseEntity<EducationResponseDTO> updateEducations(@Valid @RequestBody EducationRequestDTO educationRequestDTO, @RequestParam UUID userId) {
        Education education = userProfileMapper.toEducation(educationRequestDTO, userId);
        Education savedEducation = educationUseCases.modify(education, userId);
        return ResponseEntity.ok(userProfileMapper.toEducationResponseDTO(savedEducation));
    }

    @GetMapping("/education/{userId}")
    @Tag(name = "Education", description = "Operations related to managing user's education")
    public ResponseEntity<EducationResponseDTO> getEducationByUserId(@PathVariable UUID userId) {
        Education education = educationUseCases.getByUserId(userId);
        return ResponseEntity.ok(userProfileMapper.toEducationResponseDTO(education));
    }

    @DeleteMapping("/education/{id}")
    @Tag(name = "Education", description = "Operations related to managing user's education")
    public ResponseEntity<Void> deleteEducation(@PathVariable UUID id) {
        educationUseCases.deleteById(id);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/training")
    @Tag(name = "Training", description = "Operations related to managing user's training")
    public ResponseEntity<TrainingResponseDTO> uploadTrainings(@Valid @RequestBody TrainingRequestDTO trainingRequestDTO, @RequestParam UUID userId) {
        Training training = userProfileMapper.toTraining(trainingRequestDTO, userId);
        Training savedTraining = trainingUseCases.save(training);
        return ResponseEntity.ok(userProfileMapper.toTrainingResponseDTO(savedTraining));
    }

    @PutMapping("/training")
    @Tag(name = "Training", description = "Operations related to managing user's training")
    public ResponseEntity<TrainingResponseDTO> updateTrainings(@Valid @RequestBody TrainingRequestDTO trainingRequestDTO, @RequestParam UUID userId) {
        Training training = userProfileMapper.toTraining(trainingRequestDTO, userId);
        Training savedTraining = trainingUseCases.modify(training, userId);
        return ResponseEntity.ok(userProfileMapper.toTrainingResponseDTO(savedTraining));
    }

    @GetMapping("/training/{userId}")
    @Tag(name = "Training", description = "Operations related to managing user's training")
    public ResponseEntity<TrainingResponseDTO> getTrainingByUserId(@PathVariable UUID userId) {
        Training training = trainingUseCases.getByUserId(userId);
        return ResponseEntity.ok(userProfileMapper.toTrainingResponseDTO(training));
    }

    @DeleteMapping("/training/{id}")
    @Tag(name = "Training", description = "Operations related to managing user's training")
    public ResponseEntity<Void> deleteTraining(@PathVariable UUID id) {
        trainingUseCases.deleteById(id);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/work-experience")
    @Tag(name = "Work Experience", description = "Operations related to managing user's work experience")
    public ResponseEntity<WorkExperienceResponseDTO> uploadWorkExperiences(@Valid @RequestBody WorkExperienceRequestDTO workExperienceRequestDTO, @RequestParam UUID userId) {
        WorkExperience workExperience = userProfileMapper.toWorkExperience(workExperienceRequestDTO, userId);
        WorkExperience savedWorkExperience = workExperienceUseCases.save(workExperience);
        return ResponseEntity.ok(userProfileMapper.toWorkExperienceResponseDTO(savedWorkExperience));
    }

    @PutMapping("/work-experience")
    @Tag(name = "Work Experience", description = "Operations related to managing user's work experience")
    public ResponseEntity<WorkExperienceResponseDTO> updateWorkExperiences(@Valid @RequestBody WorkExperienceRequestDTO workExperienceRequestDTO, @RequestParam UUID userId) {
        WorkExperience workExperience = userProfileMapper.toWorkExperience(workExperienceRequestDTO, userId);
        WorkExperience savedWorkExperience = workExperienceUseCases.modify(workExperience, userId);
        return ResponseEntity.ok(userProfileMapper.toWorkExperienceResponseDTO(savedWorkExperience));
    }

    @GetMapping("/work-experience/{userId}")
    @Tag(name = "Work Experience", description = "Operations related to managing user's work experience")
    public ResponseEntity<WorkExperienceResponseDTO> getWorkExperienceByUserId(@PathVariable UUID userId) {
        WorkExperience workExperience = workExperienceUseCases.getByUserId(userId);
        return ResponseEntity.ok(userProfileMapper.toWorkExperienceResponseDTO(workExperience));
    }

    @DeleteMapping("/work-experience/{id}")
    @Tag(name = "Work Experience", description = "Operations related to managing user's work experience")
    public ResponseEntity<Void> deleteWorkExperience(@PathVariable UUID id) {
        workExperienceUseCases.deleteById(id);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/user-constraint")
    @Tag(name = "User Constraint", description = "Operations related to managing user's constraints")
    public ResponseEntity<UserConstraintsResponseDTO> uploadUserConstraints(@Valid @RequestBody UserConstraintsRequestDTO userConstraintsRequestDTO, @RequestParam UUID userId) {
        UserConstraint userConstraint = userProfileMapper.toUserConstraint(userConstraintsRequestDTO, userId);
        UserConstraint savedUserConstraint = useConstraintUseCases.save(userConstraint);
        return ResponseEntity.ok(userProfileMapper.toUserConstraintResponseDTO(savedUserConstraint));
    }

    @PutMapping("/user-constraint")
    @Tag(name = "User Constraint", description = "Operations related to managing user's constraints")
    public ResponseEntity<UserConstraintsResponseDTO> updateUserConstraints(@Valid @RequestBody UserConstraintsRequestDTO userConstraintsRequestDTO, @RequestParam UUID userId) {
        UserConstraint userConstraint = userProfileMapper.toUserConstraint(userConstraintsRequestDTO, userId);
        UserConstraint savedUserConstraint = useConstraintUseCases.modify(userConstraint, userId);
        return ResponseEntity.ok(userProfileMapper.toUserConstraintResponseDTO(savedUserConstraint));
    }

    @GetMapping("/user-constraint/{userId}")
    @Tag(name = "User Constraint", description = "Operations related to managing user's constraints")
    public ResponseEntity<UserConstraintsResponseDTO> getUserConstraintByUserId(@PathVariable UUID userId) {
        UserConstraint userConstraint = useConstraintUseCases.getByUserId(userId);
        return ResponseEntity.ok(userProfileMapper.toUserConstraintResponseDTO(userConstraint));
    }

    @DeleteMapping("/user-constraint/{id}")
    @Tag(name = "User Constraint", description = "Operations related to managing user's constraints")
    public ResponseEntity<Void> deleteUserConstraint(@PathVariable UUID id) {
        useConstraintUseCases.deleteById(id);
        return ResponseEntity.ok().build();
    }
}