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
    public ResponseEntity<EducationResponseDTO> uploadEducations(@RequestBody EducationRequestDTO educationRequestDTO, @RequestParam UUID userId) {
        Education education = userProfileMapper.toEducation(educationRequestDTO, userId);
        Education savedEducation = educationUseCases.save(education);
        return ResponseEntity.ok(userProfileMapper.toEducationResponseDTO(savedEducation));
    }

    @PutMapping("/education")
    @Tag(name = "Education", description = "Operations related to managing user's education")
    public ResponseEntity<EducationResponseDTO> updateEducations(@RequestBody EducationRequestDTO educationRequestDTO, @RequestParam UUID userId) {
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
        educationUseCases.delete(id);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/training")
    @Tag(name = "Training", description = "Operations related to managing user's training")
    public ResponseEntity<TrainingResponseDTO> uploadTrainings(@RequestBody TrainingRequestDTO trainingRequestDTO, @RequestParam UUID userId) {
        Training training = userProfileMapper.toTraining(trainingRequestDTO, userId);
        Training savedTraining = trainingUseCases.save(training);
        return ResponseEntity.ok(userProfileMapper.toTrainingResponseDTO(savedTraining));
    }

    @PutMapping("/training")
    @Tag(name = "Training", description = "Operations related to managing user's training")
    public ResponseEntity<TrainingResponseDTO> updateTrainings(@RequestBody TrainingRequestDTO trainingRequestDTO, @RequestParam UUID userId) {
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
        trainingUseCases.delete(id);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/workexperience")
    @Tag(name = "Work Experience", description = "Operations related to managing user's work experience")
    public ResponseEntity<WorkExperienceResponseDTO> uploadWorkExperiences(@RequestBody WorkExperienceRequestDTO workExperienceRequestDTO, @RequestParam UUID userId) {
        WorkExperience workExperience = userProfileMapper.toWorkExperience(workExperienceRequestDTO, userId);
        WorkExperience savedWorkExperience = workExperienceUseCases.save(workExperience);
        return ResponseEntity.ok(userProfileMapper.toWorkExperienceResponseDTO(savedWorkExperience));
    }

    @PutMapping("/workexperience")
    @Tag(name = "Work Experience", description = "Operations related to managing user's work experience")
    public ResponseEntity<WorkExperienceResponseDTO> updateWorkExperiences(@RequestBody WorkExperienceRequestDTO workExperienceRequestDTO, @RequestParam UUID userId) {
        WorkExperience workExperience = userProfileMapper.toWorkExperience(workExperienceRequestDTO, userId);
        WorkExperience savedWorkExperience = workExperienceUseCases.modify(workExperience, userId);
        return ResponseEntity.ok(userProfileMapper.toWorkExperienceResponseDTO(savedWorkExperience));
    }

    @GetMapping("/workexperience/{userId}")
    @Tag(name = "Work Experience", description = "Operations related to managing user's work experience")
    public ResponseEntity<WorkExperienceResponseDTO> getWorkExperienceByUserId(@PathVariable UUID userId) {
        WorkExperience workExperience = workExperienceUseCases.getByUserId(userId);
        return ResponseEntity.ok(userProfileMapper.toWorkExperienceResponseDTO(workExperience));
    }

    @DeleteMapping("/workexperience/{id}")
    @Tag(name = "Work Experience", description = "Operations related to managing user's work experience")
    public ResponseEntity<Void> deleteWorkExperience(@PathVariable UUID id) {
        workExperienceUseCases.delete(id);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/userconstraint")
    @Tag(name = "User Constraint", description = "Operations related to managing user's constraints")
    public ResponseEntity<UserConstraintsResponseDTO> uploadUserConstraints(@RequestBody UserConstraintsRequestDTO userConstraintsRequestDTO, @RequestParam UUID userId) {
        UserConstraint userConstraint = userProfileMapper.toUserConstraint(userConstraintsRequestDTO, userId);
        UserConstraint savedUserConstraint = useConstraintUseCases.save(userConstraint);
        return ResponseEntity.ok(userProfileMapper.toUserConstraintResponseDTO(savedUserConstraint));
    }

    @PutMapping("/userconstraint")
    @Tag(name = "User Constraint", description = "Operations related to managing user's constraints")
    public ResponseEntity<UserConstraintsResponseDTO> updateUserConstraints(@RequestBody UserConstraintsRequestDTO userConstraintsRequestDTO, @RequestParam UUID userId) {
        UserConstraint userConstraint = userProfileMapper.toUserConstraint(userConstraintsRequestDTO, userId);
        UserConstraint savedUserConstraint = useConstraintUseCases.modify(userConstraint, userId);
        return ResponseEntity.ok(userProfileMapper.toUserConstraintResponseDTO(savedUserConstraint));
    }

    @GetMapping("/userconstraint/{userId}")
    @Tag(name = "User Constraint", description = "Operations related to managing user's constraints")
    public ResponseEntity<UserConstraintsResponseDTO> getUserConstraintByUserId(@PathVariable UUID userId) {
        UserConstraint userConstraint = useConstraintUseCases.getByUserId(userId);
        return ResponseEntity.ok(userProfileMapper.toUserConstraintResponseDTO(userConstraint));
    }

    @DeleteMapping("/userconstraint/{id}")
    @Tag(name = "User Constraint", description = "Operations related to managing user's constraints")
    public ResponseEntity<Void> deleteUserConstraint(@PathVariable UUID id) {
        useConstraintUseCases.delete(id);
        return ResponseEntity.ok().build();
    }
}