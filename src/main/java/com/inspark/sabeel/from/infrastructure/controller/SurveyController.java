package com.inspark.sabeel.from.infrastructure.controller;

import com.inspark.sabeel.from.domain.model.Survey;
import com.inspark.sabeel.from.domain.port.input.SurveyUseCases;
import com.inspark.sabeel.from.infrastructure.dto.request.SurveyRequestDTO;
import com.inspark.sabeel.from.infrastructure.dto.response.SurveyResponseDTO;
import com.inspark.sabeel.from.infrastructure.mapper.SurveyMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/surveys")
@RequiredArgsConstructor
public class SurveyController {
    private final SurveyUseCases surveyService;
    private final SurveyMapper surveyMapper;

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
}