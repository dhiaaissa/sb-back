package com.inspark.sabeel.survey.infrastructure.controller;

import com.inspark.sabeel.survey.domain.enums.SurveyCategory;
import com.inspark.sabeel.survey.domain.model.PsychologicalState;
import com.inspark.sabeel.survey.domain.model.Survey;
import com.inspark.sabeel.survey.domain.model.SurveyStatus;
import com.inspark.sabeel.survey.domain.model.UserAnswer;
import com.inspark.sabeel.survey.domain.port.input.SurveyUseCases;
import com.inspark.sabeel.survey.domain.port.input.UserAnswerUseCases;
import com.inspark.sabeel.survey.infrastructure.dto.request.SurveyRequestDTO;
import com.inspark.sabeel.survey.infrastructure.dto.request.UserAnswerRequestDto;
import com.inspark.sabeel.survey.infrastructure.dto.response.*;
import com.inspark.sabeel.survey.infrastructure.mapper.PsychologicalStateMapper;
import com.inspark.sabeel.survey.infrastructure.mapper.SurveyMapper;
import com.inspark.sabeel.survey.infrastructure.mapper.SurveyStatusMapper;
import com.inspark.sabeel.survey.infrastructure.mapper.UserAnswerMapper;
import com.inspark.sabeel.utils.AuthUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/surveys")
@RequiredArgsConstructor
@Tag(name = "Survey Controller", description = "Endpoints for managing surveys and user answers")
public class SurveyController {
    private final SurveyUseCases surveyService;
    private final SurveyMapper surveyMapper;
    private final SurveyStatusMapper surveyStatusMapper;
    private final UserAnswerUseCases userAnswerUseCase;
    private final UserAnswerMapper userAnswerMapper;
    private final PsychologicalStateMapper psychologicalStateMapper;

    @PostMapping("/create")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create a new survey")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "201",
                        description = "Survey created successfully",
                        content =
                                @Content(
                                        mediaType = "application/json",
                                        schema = @Schema(implementation = SurveyResponseDTO.class))),
                @ApiResponse(
                        responseCode = "400",
                        description = "Bad request",
                        content = @Content(schema = @Schema(hidden = true))),
                @ApiResponse(
                        responseCode = "500",
                        description = "Internal server error",
                        content = @Content(schema = @Schema(hidden = true)))
            })
    public SurveyResponseDTO createSurvey(@RequestBody SurveyRequestDTO surveyRequestDTO) {
        Survey survey = surveyMapper.toSurvey(surveyRequestDTO);
        survey = surveyService.createSurvey(survey);
        return surveyMapper.toSurveyResponseDTO(survey);
    }

    @PutMapping("/update/{id}")
    @ResponseStatus(HttpStatus.OK)
    @Operation(summary = "Update an existing survey")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "200",
                        description = "Survey updated successfully",
                        content =
                                @Content(
                                        mediaType = "application/json",
                                        schema = @Schema(implementation = SurveyResponseDTO.class))),
                @ApiResponse(
                        responseCode = "400",
                        description = "Bad request",
                        content = @Content(schema = @Schema(hidden = true))),
                @ApiResponse(
                        responseCode = "404",
                        description = "Survey not found",
                        content = @Content(schema = @Schema(hidden = true))),
                @ApiResponse(
                        responseCode = "500",
                        description = "Internal server error",
                        content = @Content(schema = @Schema(hidden = true)))
            })
    public SurveyResponseDTO updateSurvey(
            @Parameter(description = "ID of the survey to be updated", required = true) @PathVariable UUID id,
            @RequestBody SurveyRequestDTO surveyRequestDTO) {
        Survey survey = surveyMapper.toSurvey(surveyRequestDTO);
        survey = surveyService.updateSurvey(id, survey);
        return surveyMapper.toSurveyResponseDTO(survey);
    }

    @DeleteMapping("/delete/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Delete a survey")
    @ApiResponses(
            value = {
                @ApiResponse(responseCode = "204", description = "Survey deleted successfully"),
                @ApiResponse(
                        responseCode = "404",
                        description = "Survey not found",
                        content = @Content(schema = @Schema(hidden = true))),
                @ApiResponse(
                        responseCode = "500",
                        description = "Internal server error",
                        content = @Content(schema = @Schema(hidden = true)))
            })
    public void deleteSurvey(
            @Parameter(description = "ID of the survey to be deleted", required = true) @PathVariable UUID id) {
        surveyService.deleteSurvey(id);
    }

    @GetMapping("/category/{category}")
    @ResponseStatus(HttpStatus.OK)
    @Operation(summary = "Get surveys by category")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "200",
                        description = "Surveys retrieved successfully",
                        content =
                                @Content(
                                        mediaType = "application/json",
                                        schema = @Schema(type = "array", implementation = SurveyResponseDTO.class))),
                @ApiResponse(
                        responseCode = "404",
                        description = "No surveys found for the given category",
                        content = @Content(schema = @Schema(hidden = true))),
                @ApiResponse(
                        responseCode = "500",
                        description = "Internal server error",
                        content = @Content(schema = @Schema(hidden = true)))
            })
    public List<SurveyResponseDTO> getSurveysByCategory(
            @Parameter(description = "Category of surveys to retrieve", required = true) @PathVariable
                    SurveyCategory category) {
        List<Survey> surveys = surveyService.getSurveysByCategory(category);
        return surveys.stream().map(surveyMapper::toSurveyResponseDTO).collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SurveyResponseDTO> getSurveyById(
            @Parameter(description = "ID of the survey to retrieve", required = true) @PathVariable UUID id) {
        Survey survey = surveyService.getSurveyById(id);
        return ResponseEntity.ok(surveyMapper.toSurveyResponseDTO(survey));
    }

    @GetMapping("/all")
    @ResponseStatus(HttpStatus.OK)
    @Operation(summary = "Get all surveys")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "200",
                        description = "Surveys retrieved successfully",
                        content =
                                @Content(
                                        mediaType = "application/json",
                                        schema = @Schema(type = "array", implementation = SurveyResponseDTO.class))),
                @ApiResponse(
                        responseCode = "500",
                        description = "Internal server error",
                        content = @Content(schema = @Schema(hidden = true)))
            })
    public List<SurveyResponseDTO> getAllSurveys() {
        List<Survey> surveys = surveyService.getAllSurveys();
        return surveys.stream().map(surveyMapper::toSurveyResponseDTO).collect(Collectors.toList());
    }

    @PostMapping("/answer/{surveyId}")
    @Operation(summary = "Save user answers for a survey")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "200",
                        description = "Answers saved successfully",
                        content =
                                @Content(
                                        mediaType = "application/json",
                                        schema = @Schema(type = "array", implementation = AnswerResponseDto.class))),
                @ApiResponse(
                        responseCode = "400",
                        description = "Bad request",
                        content = @Content(schema = @Schema(hidden = true))),
                @ApiResponse(
                        responseCode = "404",
                        description = "Survey not found",
                        content = @Content(schema = @Schema(hidden = true))),
                @ApiResponse(
                        responseCode = "500",
                        description = "Internal server error",
                        content = @Content(schema = @Schema(hidden = true)))
            })
    public ResponseEntity<List<AnswerResponseDto>> saveUserAnswers(
            @RequestBody UserAnswerRequestDto requestDto,
            @Parameter(description = "ID of the survey to answer", required = true) @PathVariable UUID surveyId) {
        UUID userId = AuthUtils.getCurrentUserId();
        List<UserAnswer> userAnswers = userAnswerUseCase.saveUserAnswers(requestDto.answers(), surveyId, userId);
        List<AnswerResponseDto> responseDtos =
                userAnswers.stream().map(userAnswerMapper::toAnswerResponseDto).collect(Collectors.toList());
        return ResponseEntity.ok(responseDtos);
    }

    @GetMapping("/answers")
    @Operation(summary = "Get user answers for the current user")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "200",
                        description = "User answers retrieved successfully",
                        content =
                                @Content(
                                        mediaType = "application/json",
                                        schema = @Schema(implementation = UserAnwserResponseDto.class))),
                @ApiResponse(
                        responseCode = "404",
                        description = "No answers found for the user",
                        content = @Content(schema = @Schema(hidden = true))),
                @ApiResponse(
                        responseCode = "500",
                        description = "Internal server error",
                        content = @Content(schema = @Schema(hidden = true)))
            })
    public ResponseEntity<UserAnwserResponseDto> getUserAnswer() {
        UUID userId = AuthUtils.getCurrentUserId();
        List<UserAnswer> userAnswers = userAnswerUseCase.findAnswersByUserId(userId);
        if (userAnswers.isEmpty()) {
            return ResponseEntity.notFound().build(); // Or handle empty list as needed
        }
        UserResponseDto userDto =
                userAnswerMapper.toUserResponseDto(userAnswers.getFirst().getUser());
        List<AnswerResponseDto> answerResponseDtos =
                userAnswers.stream().map(userAnswerMapper::toAnswerResponseDto).toList();
        UserAnwserResponseDto response = new UserAnwserResponseDto(userDto, answerResponseDtos);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/state/{userId}/{surveyId}")
    @Operation(summary = "Get user psychological state for a survey")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "200",
                        description = "Psychological state retrieved successfully",
                        content =
                                @Content(
                                        mediaType = "application/json",
                                        schema = @Schema(implementation = PsychologicalStateResponseDTO.class))),
                @ApiResponse(
                        responseCode = "404",
                        description = "User or Survey not found",
                        content = @Content(schema = @Schema(hidden = true))),
                @ApiResponse(
                        responseCode = "500",
                        description = "Internal server error",
                        content = @Content(schema = @Schema(hidden = true)))
            })
    public ResponseEntity<PsychologicalStateResponseDTO> getUserPsychologicalState(
            @Parameter(description = "ID of the user", required = true) @PathVariable UUID userId,
            @Parameter(description = "ID of the survey", required = true) @PathVariable UUID surveyId) {
        PsychologicalState state = surveyService.calculateState(userId, surveyId);
        state = surveyService.saveState(state);
        List<UserAnswer> userAnswers = userAnswerUseCase.findAnswersByUserId(userId);
        List<UserResponseDto> userResponseDtos = userAnswers.stream()
                .map(userAnswerMapper::toUserAnswerResponseDto)
                .toList();
        PsychologicalStateResponseDTO response =
                psychologicalStateMapper.toPsychologicalStateResponseDto(state, userResponseDtos);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/status")
    @ResponseStatus(HttpStatus.OK)
    @Operation(summary = "Get survey status by user ID")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "200",
                        description = "Survey status retrieved successfully",
                        content =
                                @Content(
                                        mediaType = "application/json",
                                        schema =
                                                @Schema(
                                                        type = "array",
                                                        implementation = SurveyStatusResponseDTO.class))),
                @ApiResponse(
                        responseCode = "404",
                        description = "User not found",
                        content = @Content(schema = @Schema(hidden = true))),
                @ApiResponse(
                        responseCode = "500",
                        description = "Internal server error",
                        content = @Content(schema = @Schema(hidden = true)))
            })
    public ResponseEntity<List<SurveyStatusResponseDTO>> getSurveyStatusByUserId() {
        UUID userId = AuthUtils.getCurrentAuthenticatedUserId();
        List<SurveyStatus> statuses = userAnswerUseCase.getSurveyStatusByUserId(userId);

        List<SurveyStatusResponseDTO> response =
                statuses.stream().map(surveyStatusMapper::toDTO).collect(Collectors.toList());

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{surveyId}/questions/{questionId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Delete a question from a survey")
    @ApiResponses(
            value = {
                @ApiResponse(responseCode = "204", description = "Question deleted successfully"),
                @ApiResponse(
                        responseCode = "404",
                        description = "Survey or question not found",
                        content = @Content(schema = @Schema(hidden = true))),
                @ApiResponse(
                        responseCode = "500",
                        description = "Internal server error",
                        content = @Content(schema = @Schema(hidden = true)))
            })
    public void deleteQuestion(
            @Parameter(description = "ID of the survey", required = true) @PathVariable UUID surveyId,
            @Parameter(description = "ID of the question to be deleted", required = true) @PathVariable
                    UUID questionId) {
        surveyService.deleteQuestion(surveyId, questionId);
    }

    @DeleteMapping("/{surveyId}/questions/{questionId}/options/{optionId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Delete an option from a question")
    @ApiResponses(
            value = {
                @ApiResponse(responseCode = "204", description = "Option deleted successfully"),
                @ApiResponse(
                        responseCode = "404",
                        description = "Survey, question, or option not found",
                        content = @Content(schema = @Schema(hidden = true))),
                @ApiResponse(
                        responseCode = "500",
                        description = "Internal server error",
                        content = @Content(schema = @Schema(hidden = true)))
            })
    public void deleteOption(
            @Parameter(description = "ID of the survey", required = true) @PathVariable UUID surveyId,
            @Parameter(description = "ID of the question", required = true) @PathVariable UUID questionId,
            @Parameter(description = "ID of the option to be deleted", required = true) @PathVariable UUID optionId) {
        surveyService.deleteOption(surveyId, questionId, optionId);
    }
}
