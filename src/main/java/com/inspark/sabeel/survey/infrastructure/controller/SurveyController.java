package com.inspark.sabeel.survey.infrastructure.controller;

import com.inspark.sabeel.survey.domain.model.PsychologicalState;
import com.inspark.sabeel.survey.domain.model.Survey;
import com.inspark.sabeel.survey.domain.model.UserAnswer;
import com.inspark.sabeel.survey.domain.port.input.SurveyUseCases;
import com.inspark.sabeel.survey.domain.port.input.UserAnswerUseCases;
import com.inspark.sabeel.survey.infrastructure.dto.request.SurveyRequestDTO;
import com.inspark.sabeel.survey.infrastructure.dto.request.UserAnswerRequestDto;
import com.inspark.sabeel.survey.infrastructure.dto.response.*;
import com.inspark.sabeel.survey.infrastructure.mapper.PsychologicalStateMapper;
import com.inspark.sabeel.survey.infrastructure.mapper.SurveyMapper;
import com.inspark.sabeel.survey.infrastructure.mapper.UserAnswerMapper;
import com.inspark.sabeel.utils.AuthUtils;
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
public class SurveyController {
  private final SurveyUseCases surveyService;
  private final SurveyMapper surveyMapper;
  private final UserAnswerUseCases userAnswerUseCase;
  private final UserAnswerMapper userAnswerMapper;
  private final PsychologicalStateMapper psychologicalStateMapper;

  @PostMapping("/create")
  @ResponseStatus(HttpStatus.CREATED)
  public SurveyResponseDTO createSurvey(@RequestBody SurveyRequestDTO surveyRequestDTO) {
    Survey survey = surveyMapper.toSurvey(surveyRequestDTO);
    survey = surveyService.createSurvey(survey);
    return surveyMapper.toSurveyResponseDTO(survey);
  }

  @PutMapping("/update/{id}")
  @ResponseStatus(HttpStatus.OK)
  public SurveyResponseDTO updateSurvey(
      @PathVariable UUID id, @RequestBody SurveyRequestDTO surveyRequestDTO) {
    Survey survey = surveyMapper.toSurvey(surveyRequestDTO);
    survey = surveyService.updateSurvey(id, survey);
    return surveyMapper.toSurveyResponseDTO(survey);
  }

  @DeleteMapping("/delete/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void deleteSurvey(@PathVariable UUID id) {
    surveyService.deleteSurvey(id);
  }

  @GetMapping("/category/{category}")
  @ResponseStatus(HttpStatus.OK)
  public List<SurveyResponseDTO> getSurveysByCategory(@PathVariable String category) {
    List<Survey> surveys = surveyService.getSurveysByCategory(category);
    return surveys.stream().map(surveyMapper::toSurveyResponseDTO).collect(Collectors.toList());
  }

  @GetMapping("/all")
  @ResponseStatus(HttpStatus.OK)
  public List<SurveyResponseDTO> getAllSurveys() {
    List<Survey> surveys = surveyService.getAllSurveys();
    return surveys.stream().map(surveyMapper::toSurveyResponseDTO).collect(Collectors.toList());
  }

  @PostMapping("/answer/{surveyId}")
  public ResponseEntity<List<AnswerResponseDto>> saveUserAnswers(
      @RequestBody UserAnswerRequestDto requestDto, @PathVariable UUID surveyId) {
    UUID userId = AuthUtils.getCurrentUserId();
    List<UserAnswer> userAnswers =
        userAnswerUseCase.saveUserAnswers(requestDto.answers(), surveyId, userId);
    List<AnswerResponseDto> responseDtos =
        userAnswers.stream()
            .map(userAnswerMapper::toAnswerResponseDto)
            .collect(Collectors.toList());
    return ResponseEntity.ok(responseDtos);
  }

  @GetMapping("/answers")
  public ResponseEntity<UserAnwserResponseDto> getUserAnswer() {
    UUID userId = AuthUtils.getCurrentUserId();
    List<UserAnswer> userAnswers = userAnswerUseCase.findAnswersByUserId(userId);
    UserResponseDto userDto = userAnswerMapper.toUserResponseDto(userAnswers.getFirst().getUser());
    List<AnswerResponseDto> answerResponseDtos =
        userAnswers.stream().map(userAnswerMapper::toAnswerResponseDto).toList();
    UserAnwserResponseDto response = new UserAnwserResponseDto(userDto, answerResponseDtos);
    return ResponseEntity.ok(response);
  }

  @GetMapping("/state/{userId}/{surveyId}")
  public ResponseEntity<PsychologicalStateResponseDTO> getUserPsychologicalState(
      @PathVariable UUID userId, @PathVariable UUID surveyId) {
    PsychologicalState state = surveyService.calculateState(userId, surveyId);
    state = surveyService.saveState(state);
    List<UserAnswer> userAnswers = userAnswerUseCase.findAnswersByUserId(userId);
    List<UserResponseDto> userResponseDtos =
        userAnswers.stream().map(userAnswerMapper::toUserAnswerResponseDto).toList();
    PsychologicalStateResponseDTO response =
        psychologicalStateMapper.toPsychologicalStateResponseDto(state, userResponseDtos);
    return ResponseEntity.ok(response);
  }
}
