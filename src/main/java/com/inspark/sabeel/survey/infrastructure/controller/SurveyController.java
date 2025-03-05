package com.inspark.sabeel.survey.infrastructure.controller;

import com.inspark.sabeel.survey.domain.model.Survey;
import com.inspark.sabeel.survey.domain.model.UserAnswer;
import com.inspark.sabeel.survey.domain.port.input.SurveyUseCases;
import com.inspark.sabeel.survey.domain.port.input.UserAnswerUseCases;
import com.inspark.sabeel.survey.infrastructure.dto.request.SurveyRequestDTO;
import com.inspark.sabeel.survey.infrastructure.dto.request.UserAnswerRequestDto;
import com.inspark.sabeel.survey.infrastructure.dto.response.AnswerResponseDto;
import com.inspark.sabeel.survey.infrastructure.dto.response.SurveyResponseDTO;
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

    @PostMapping("/create")
    @ResponseStatus(HttpStatus.CREATED)
    public SurveyResponseDTO createSurvey(@RequestBody SurveyRequestDTO surveyRequestDTO) {
        Survey survey = surveyMapper.toSurvey(surveyRequestDTO);
        survey = surveyService.createSurvey(survey);
        return surveyMapper.toSurveyResponseDTO(survey);
    }

    @PutMapping("/update/{id}")
    @ResponseStatus(HttpStatus.OK)
    public SurveyResponseDTO updateSurvey(@PathVariable UUID id, @RequestBody SurveyRequestDTO surveyRequestDTO) {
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
    public ResponseEntity<Void> saveUserAnswers(
            @RequestBody UserAnswerRequestDto requestDto, @PathVariable UUID surveyId) {
        UUID userId = AuthUtils.getCurrentUserId();
        userAnswerUseCase.saveUserAnswers(requestDto.answers(), surveyId, userId);
        //    List<UserAnswerResponseDto> responseDtos =
        //        userAnswers.stream()
        //            .map(userAnswerMapper::toUserAnswerResponseDto)
        //            .collect(Collectors.toList());
        return ResponseEntity.ok().build();
    }

    @GetMapping("/answers")
    public ResponseEntity<List<AnswerResponseDto>> getUserAnswer() {
        UUID userId = AuthUtils.getCurrentUserId();
        List<UserAnswer> userAnswer = userAnswerUseCase.findAnswersByUserId(userId);
        List<AnswerResponseDto> responseDtos =
                userAnswer.stream().map(userAnswerMapper::toAnswerResponseDto).toList();
        return ResponseEntity.ok(responseDtos);
    }
}
