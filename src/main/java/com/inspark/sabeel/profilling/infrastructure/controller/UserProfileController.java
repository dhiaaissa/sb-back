package com.inspark.sabeel.profilling.infrastructure.controller;

import com.inspark.sabeel.partners.domain.model.Skill;
import com.inspark.sabeel.partners.infrastructure.mapper.SkillsMapper;
import com.inspark.sabeel.profilling.domain.model.Education;
import com.inspark.sabeel.profilling.domain.model.UserConstraint;
import com.inspark.sabeel.profilling.domain.model.UserTraining;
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
import com.inspark.sabeel.utils.AuthUtils;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/users/profile")
@RequiredArgsConstructor
public class UserProfileController {
    private final EducationUseCases educationUseCases;
    private final UserTrainingUseCases userTrainingUseCases;
    private final WorkExperienceUseCases workExperienceUseCases;
    private final UserConstraintUseCases useConstraintUseCases;
    private final UserProfileMapper userProfileMapper;
    private final SkillsMapper skillsMapper;

    @PostMapping("/education")
    @Tag(name = "Education", description = "Operations related to managing user's education")
    public ResponseEntity<EducationResponseDTO> uploadEducations(
            @Valid @RequestBody EducationRequestDTO educationRequestDTO) {
        UUID userId = AuthUtils.getCurrentUserId();
        Education education = userProfileMapper.toEducation(educationRequestDTO, userId);
        Education savedEducation = educationUseCases.save(education);
        return ResponseEntity.ok(userProfileMapper.toEducationResponseDTO(savedEducation));
    }

    @PutMapping("/education")
    @Tag(name = "Education", description = "Operations related to managing user's education")
    public ResponseEntity<EducationResponseDTO> updateEducations(
            @Valid @RequestBody EducationRequestDTO educationRequestDTO) {
        UUID userId = AuthUtils.getCurrentUserId();

        Education education = userProfileMapper.toEducation(educationRequestDTO, userId);
        Education savedEducation = educationUseCases.save(education);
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
    public ResponseEntity<TrainingResponseDTO> uploadTrainings(
            @Valid @RequestBody TrainingRequestDTO trainingRequestDTO) {
        UUID userId = AuthUtils.getCurrentUserId();

        UserTraining userTraining = userProfileMapper.toTraining(trainingRequestDTO, userId);
        UserTraining savedUserTraining = userTrainingUseCases.save(userTraining);
        return ResponseEntity.ok(userProfileMapper.toTrainingResponseDTO(savedUserTraining));
    }

    @PutMapping("/training")
    @Tag(name = "Training", description = "Operations related to managing user's training")
    public ResponseEntity<TrainingResponseDTO> updateTrainings(
            @Valid @RequestBody TrainingRequestDTO trainingRequestDTO) {
        UUID userId = AuthUtils.getCurrentUserId();

        UserTraining userTraining = userProfileMapper.toTraining(trainingRequestDTO, userId);
        UserTraining savedUserTraining = userTrainingUseCases.save(userTraining);
        return ResponseEntity.ok(userProfileMapper.toTrainingResponseDTO(savedUserTraining));
    }

    @GetMapping("/training/{userId}")
    @Tag(name = "Training", description = "Operations related to managing user's training")
    public ResponseEntity<TrainingResponseDTO> getTrainingByUserId(@PathVariable UUID userId) {
        UserTraining userTraining = userTrainingUseCases.getByUserId(userId);
        return ResponseEntity.ok(userProfileMapper.toTrainingResponseDTO(userTraining));
    }

    @DeleteMapping("/training/{id}")
    @Tag(name = "Training", description = "Operations related to managing user's training")
    public ResponseEntity<Void> deleteTraining(@PathVariable UUID id) {
        userTrainingUseCases.deleteById(id);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/work-experience")
    @Tag(name = "Work Experience", description = "Operations related to managing user's work experience")
    public ResponseEntity<WorkExperienceResponseDTO> uploadWorkExperiences(
            @Valid @RequestBody WorkExperienceRequestDTO request) {
        UUID userId = AuthUtils.getCurrentUserId();
        WorkExperience workExperience = userProfileMapper.toWorkExperience(request, userId);
        Set<Skill> skills =
                request.skills().stream().map(skillsMapper::fromRequestDto).collect(Collectors.toSet());
        WorkExperience savedWorkExperience = workExperienceUseCases.save(workExperience, skills, userId);
        return ResponseEntity.ok(userProfileMapper.toWorkExperienceResponseDTO(savedWorkExperience));
    }

    @PutMapping("/work-experience")
    @Tag(name = "Work Experience", description = "Operations related to managing user's work experience")
    public ResponseEntity<WorkExperienceResponseDTO> updateWorkExperiences(
            @Valid @RequestBody WorkExperienceRequestDTO workExperienceRequestDTO) {
        UUID userId = AuthUtils.getCurrentUserId();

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
    public ResponseEntity<UserConstraintsResponseDTO> uploadUserConstraints(
            @Valid @RequestBody UserConstraintsRequestDTO userConstraintsRequestDTO) {
        UUID userId = AuthUtils.getCurrentUserId();

        UserConstraint userConstraint = userProfileMapper.toUserConstraint(userConstraintsRequestDTO, userId);
        UserConstraint savedUserConstraint = useConstraintUseCases.save(userConstraint);
        return ResponseEntity.ok(userProfileMapper.toUserConstraintResponseDTO(savedUserConstraint));
    }

    @PutMapping("/user-constraint")
    @Tag(name = "User Constraint", description = "Operations related to managing user's constraints")
    public ResponseEntity<UserConstraintsResponseDTO> updateUserConstraints(
            @Valid @RequestBody UserConstraintsRequestDTO userConstraintsRequestDTO) {
        UUID userId = AuthUtils.getCurrentUserId();

        UserConstraint userConstraint = userProfileMapper.toUserConstraint(userConstraintsRequestDTO, userId);
        UserConstraint savedUserConstraint = useConstraintUseCases.save(userConstraint);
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
