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
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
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
    @Operation(summary = "Upload user education", description = "Uploads education details for the current user.")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "200",
                        description = "Education details uploaded successfully",
                        content =
                                @Content(
                                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                                        schema = @Schema(implementation = EducationResponseDTO.class))),
                @ApiResponse(responseCode = "400", description = "Invalid input data", content = @Content),
                @ApiResponse(responseCode = "401", description = "Unauthorized", content = @Content),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<EducationResponseDTO> uploadEducations(
            @Valid @RequestBody EducationRequestDTO educationRequestDTO) {
        UUID userId = AuthUtils.getCurrentUserId();
        Education education = userProfileMapper.toEducation(educationRequestDTO, userId);
        Education savedEducation = educationUseCases.save(education);
        return ResponseEntity.ok(userProfileMapper.toEducationResponseDTO(savedEducation));
    }

    @PutMapping("/education")
    @Tag(name = "Education", description = "Operations related to managing user's education")
    @Operation(summary = "Update user education", description = "Updates education details for the current user.")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "200",
                        description = "Education details updated successfully",
                        content =
                                @Content(
                                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                                        schema = @Schema(implementation = EducationResponseDTO.class))),
                @ApiResponse(responseCode = "400", description = "Invalid input data", content = @Content),
                @ApiResponse(responseCode = "401", description = "Unauthorized", content = @Content),
                @ApiResponse(responseCode = "404", description = "Education record not found", content = @Content),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<EducationResponseDTO> updateEducations(
            @Valid @RequestBody EducationRequestDTO educationRequestDTO) {
        UUID userId = AuthUtils.getCurrentUserId();

        Education education = userProfileMapper.toEducation(educationRequestDTO, userId);
        Education savedEducation = educationUseCases.save(education);
        return ResponseEntity.ok(userProfileMapper.toEducationResponseDTO(savedEducation));
    }

    @GetMapping("/education/{userId}")
    @Tag(name = "Education", description = "Operations related to managing user's education")
    @Operation(summary = "Get user education by user ID", description = "Retrieves education details by user ID.")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "200",
                        description = "Successful retrieval",
                        content =
                                @Content(
                                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                                        schema = @Schema(implementation = EducationResponseDTO.class))),
                @ApiResponse(responseCode = "401", description = "Unauthorized", content = @Content),
                @ApiResponse(responseCode = "404", description = "Education record not found", content = @Content),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<EducationResponseDTO> getEducationByUserId(
            @Parameter(description = "User ID to retrieve education for", required = true) @PathVariable UUID userId) {
        Education education = educationUseCases.getByUserId(userId);
        return ResponseEntity.ok(userProfileMapper.toEducationResponseDTO(education));
    }

    @DeleteMapping("/education/{id}")
    @Tag(name = "Education", description = "Operations related to managing user's education")
    @Operation(summary = "Delete user education", description = "Deletes education details by education ID.")
    @ApiResponses(
            value = {
                @ApiResponse(responseCode = "200", description = "Education details deleted successfully"),
                @ApiResponse(responseCode = "401", description = "Unauthorized", content = @Content),
                @ApiResponse(responseCode = "404", description = "Education record not found", content = @Content),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<Void> deleteEducation(
            @Parameter(description = "Education ID to be deleted", required = true) @PathVariable UUID id) {
        educationUseCases.deleteById(id);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/training")
    @Tag(name = "Training", description = "Operations related to managing user's training")
    @Operation(summary = "Upload user training", description = "Uploads training details for the current user.")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "200",
                        description = "Training details uploaded successfully",
                        content =
                                @Content(
                                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                                        schema = @Schema(implementation = TrainingResponseDTO.class))),
                @ApiResponse(responseCode = "400", description = "Invalid input data", content = @Content),
                @ApiResponse(responseCode = "401", description = "Unauthorized", content = @Content),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<TrainingResponseDTO> uploadTrainings(
            @Valid @RequestBody TrainingRequestDTO trainingRequestDTO) {
        UUID userId = AuthUtils.getCurrentUserId();

        UserTraining userTraining = userProfileMapper.toTraining(trainingRequestDTO, userId);
        UserTraining savedUserTraining = userTrainingUseCases.save(userTraining);
        return ResponseEntity.ok(userProfileMapper.toTrainingResponseDTO(savedUserTraining));
    }

    @PutMapping("/training")
    @Tag(name = "Training", description = "Operations related to managing user's training")
    @Operation(summary = "Update user training", description = "Updates training details for the current user.")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "200",
                        description = "Training details updated successfully",
                        content =
                                @Content(
                                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                                        schema = @Schema(implementation = TrainingResponseDTO.class))),
                @ApiResponse(responseCode = "400", description = "Invalid input data", content = @Content),
                @ApiResponse(responseCode = "401", description = "Unauthorized", content = @Content),
                @ApiResponse(responseCode = "404", description = "Training record not found", content = @Content),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<TrainingResponseDTO> updateTrainings(
            @Valid @RequestBody TrainingRequestDTO trainingRequestDTO) {
        UUID userId = AuthUtils.getCurrentUserId();

        UserTraining userTraining = userProfileMapper.toTraining(trainingRequestDTO, userId);
        UserTraining savedUserTraining = userTrainingUseCases.save(userTraining);
        return ResponseEntity.ok(userProfileMapper.toTrainingResponseDTO(savedUserTraining));
    }

    @GetMapping("/training/{userId}")
    @Tag(name = "Training", description = "Operations related to managing user's training")
    @Operation(summary = "Get user training by user ID", description = "Retrieves training details by user ID.")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "200",
                        description = "Successful retrieval",
                        content =
                                @Content(
                                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                                        schema = @Schema(implementation = TrainingResponseDTO.class))),
                @ApiResponse(responseCode = "401", description = "Unauthorized", content = @Content),
                @ApiResponse(responseCode = "404", description = "Training record not found", content = @Content),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<TrainingResponseDTO> getTrainingByUserId(
            @Parameter(description = "User ID to retrieve training for", required = true) @PathVariable UUID userId) {
        UserTraining userTraining = userTrainingUseCases.getByUserId(userId);
        return ResponseEntity.ok(userProfileMapper.toTrainingResponseDTO(userTraining));
    }

    @DeleteMapping("/training/{id}")
    @Tag(name = "Training", description = "Operations related to managing user's training")
    @Operation(summary = "Delete user training", description = "Deletes training details by training ID.")
    @ApiResponses(
            value = {
                @ApiResponse(responseCode = "200", description = "Training details deleted successfully"),
                @ApiResponse(responseCode = "401", description = "Unauthorized", content = @Content),
                @ApiResponse(responseCode = "404", description = "Training record not found", content = @Content),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<Void> deleteTraining(
            @Parameter(description = "Training ID to be deleted", required = true) @PathVariable UUID id) {
        userTrainingUseCases.deleteById(id);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/work-experience")
    @Tag(name = "Work Experience", description = "Operations related to managing user's work experience")
    @Operation(
            summary = "Upload user work experience",
            description = "Uploads work experience details for the current user.")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "200",
                        description = "Work experience details uploaded successfully",
                        content =
                                @Content(
                                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                                        schema = @Schema(implementation = WorkExperienceResponseDTO.class))),
                @ApiResponse(responseCode = "400", description = "Invalid input data", content = @Content),
                @ApiResponse(responseCode = "401", description = "Unauthorized", content = @Content),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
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
    @Operation(
            summary = "Update user work experience",
            description = "Updates work experience details for the current user.")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "200",
                        description = "Work experience details updated successfully",
                        content =
                                @Content(
                                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                                        schema = @Schema(implementation = WorkExperienceResponseDTO.class))),
                @ApiResponse(responseCode = "400", description = "Invalid input data", content = @Content),
                @ApiResponse(responseCode = "401", description = "Unauthorized", content = @Content),
                @ApiResponse(
                        responseCode = "404",
                        description = "Work experience record not found",
                        content = @Content),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<WorkExperienceResponseDTO> updateWorkExperiences(
            @Valid @RequestBody WorkExperienceRequestDTO workExperienceRequestDTO) {
        UUID userId = AuthUtils.getCurrentUserId();

        WorkExperience workExperience = userProfileMapper.toWorkExperience(workExperienceRequestDTO, userId);
        WorkExperience savedWorkExperience = workExperienceUseCases.modify(workExperience, userId);
        return ResponseEntity.ok(userProfileMapper.toWorkExperienceResponseDTO(savedWorkExperience));
    }

    @GetMapping("/work-experience/{userId}")
    @Tag(name = "Work Experience", description = "Operations related to managing user's work experience")
    @Operation(
            summary = "Get user work experience by user ID",
            description = "Retrieves work experience details by user ID.")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "200",
                        description = "Successful retrieval",
                        content =
                                @Content(
                                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                                        schema = @Schema(implementation = WorkExperienceResponseDTO.class))),
                @ApiResponse(responseCode = "401", description = "Unauthorized", content = @Content),
                @ApiResponse(
                        responseCode = "404",
                        description = "Work experience record not found",
                        content = @Content),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<WorkExperienceResponseDTO> getWorkExperienceByUserId(
            @Parameter(description = "User ID to retrieve work experience for", required = true) @PathVariable
                    UUID userId) {
        WorkExperience workExperience = workExperienceUseCases.getByUserId(userId);
        return ResponseEntity.ok(userProfileMapper.toWorkExperienceResponseDTO(workExperience));
    }

    @DeleteMapping("/work-experience/{id}")
    @Tag(name = "Work Experience", description = "Operations related to managing user's work experience")
    @Operation(
            summary = "Delete user work experience",
            description = "Deletes work experience details by work experience ID.")
    @ApiResponses(
            value = {
                @ApiResponse(responseCode = "200", description = "Work experience details deleted successfully"),
                @ApiResponse(responseCode = "401", description = "Unauthorized", content = @Content),
                @ApiResponse(
                        responseCode = "404",
                        description = "Work experience record not found",
                        content = @Content),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<Void> deleteWorkExperience(
            @Parameter(description = "Work experience ID to be deleted", required = true) @PathVariable UUID id) {
        workExperienceUseCases.deleteById(id);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/user-constraint")
    @Tag(name = "User Constraint", description = "Operations related to managing user's constraints")
    @Operation(
            summary = "Upload user constraints",
            description = "Uploads user constraint details for the current user.")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "200",
                        description = "User constraints uploaded successfully",
                        content =
                                @Content(
                                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                                        schema = @Schema(implementation = UserConstraintsResponseDTO.class))),
                @ApiResponse(responseCode = "400", description = "Invalid input data", content = @Content),
                @ApiResponse(responseCode = "401", description = "Unauthorized", content = @Content),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<UserConstraintsResponseDTO> uploadUserConstraints(
            @Valid @RequestBody UserConstraintsRequestDTO userConstraintsRequestDTO) {
        UUID userId = AuthUtils.getCurrentUserId();

        UserConstraint userConstraint = userProfileMapper.toUserConstraint(userConstraintsRequestDTO, userId);
        UserConstraint savedUserConstraint = useConstraintUseCases.save(userConstraint);
        return ResponseEntity.ok(userProfileMapper.toUserConstraintResponseDTO(savedUserConstraint));
    }

    @PutMapping("/user-constraint")
    @Tag(name = "User Constraint", description = "Operations related to managing user's constraints")
    @Operation(
            summary = "Update user constraints",
            description = "Updates user constraint details for the current user.")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "200",
                        description = "User constraints updated successfully",
                        content =
                                @Content(
                                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                                        schema = @Schema(implementation = UserConstraintsResponseDTO.class))),
                @ApiResponse(responseCode = "400", description = "Invalid input data", content = @Content),
                @ApiResponse(responseCode = "401", description = "Unauthorized", content = @Content),
                @ApiResponse(
                        responseCode = "404",
                        description = "User constraint record not found",
                        content = @Content),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<UserConstraintsResponseDTO> updateUserConstraints(
            @Valid @RequestBody UserConstraintsRequestDTO userConstraintsRequestDTO) {
        UUID userId = AuthUtils.getCurrentUserId();

        UserConstraint userConstraint = userProfileMapper.toUserConstraint(userConstraintsRequestDTO, userId);
        UserConstraint savedUserConstraint = useConstraintUseCases.save(userConstraint);
        return ResponseEntity.ok(userProfileMapper.toUserConstraintResponseDTO(savedUserConstraint));
    }

    @GetMapping("/user-constraint/{userId}")
    @Tag(name = "User Constraint", description = "Operations related to managing user's constraints")
    @Operation(
            summary = "Get user constraints by user ID",
            description = "Retrieves user constraint details by user ID.")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "200",
                        description = "Successful retrieval",
                        content =
                                @Content(
                                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                                        schema = @Schema(implementation = UserConstraintsResponseDTO.class))),
                @ApiResponse(responseCode = "401", description = "Unauthorized", content = @Content),
                @ApiResponse(
                        responseCode = "404",
                        description = "User constraint record not found",
                        content = @Content),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<UserConstraintsResponseDTO> getUserConstraintByUserId(
            @Parameter(description = "User ID to retrieve user constraints for", required = true) @PathVariable
                    UUID userId) {
        UserConstraint userConstraint = useConstraintUseCases.getByUserId(userId);
        return ResponseEntity.ok(userProfileMapper.toUserConstraintResponseDTO(userConstraint));
    }

    @DeleteMapping("/user-constraint/{id}")
    @Tag(name = "User Constraint", description = "Operations related to managing user's constraints")
    @Operation(
            summary = "Delete user constraint",
            description = "Deletes user constraint details by user constraint ID.")
    @ApiResponses(
            value = {
                @ApiResponse(responseCode = "200", description = "User constraint details deleted successfully"),
                @ApiResponse(responseCode = "401", description = "Unauthorized", content = @Content),
                @ApiResponse(
                        responseCode = "404",
                        description = "User constraint record not found",
                        content = @Content),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<Void> deleteUserConstraint(
            @Parameter(description = "User constraint ID to be deleted", required = true) @PathVariable UUID id) {
        useConstraintUseCases.deleteById(id);
        return ResponseEntity.ok().build();
    }
}
