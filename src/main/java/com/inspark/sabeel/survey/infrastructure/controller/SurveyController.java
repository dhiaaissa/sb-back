package com.inspark.sabeel.survey.infrastructure.controller;

import com.inspark.sabeel.survey.domain.model.Survey;
import com.inspark.sabeel.survey.domain.port.input.SurveyUseCases;
import com.inspark.sabeel.survey.infrastructure.dto.request.SurveyRequestDTO;
import com.inspark.sabeel.survey.infrastructure.dto.response.SurveyResponseDTO;
import com.inspark.sabeel.survey.infrastructure.mapper.SurveyMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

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
        return surveys.stream()
                .map(surveyMapper::toSurveyResponseDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/all")
    @ResponseStatus(HttpStatus.OK)
    public List<SurveyResponseDTO> getAllSurveys() {
        List<Survey> surveys = surveyService.getAllSurveys();
        return surveys.stream()
                .map(surveyMapper::toSurveyResponseDTO)
                .collect(Collectors.toList());
    }
}


