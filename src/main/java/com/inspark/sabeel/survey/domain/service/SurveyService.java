package com.inspark.sabeel.survey.domain.service;

import com.inspark.sabeel.survey.domain.model.Survey;
import com.inspark.sabeel.survey.domain.port.input.SurveyUseCases;
import com.inspark.sabeel.survey.domain.port.output.SurveyRepositoryPort;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SurveyService implements SurveyUseCases {
    private final SurveyRepositoryPort surveyRepositoryPort;

    @Override
    public Survey createSurvey(Survey survey) {
        return surveyRepositoryPort.saveSurvey(survey);
    }

    @Override
    public Survey updateSurvey(UUID id, Survey survey) {
        Survey existingSurvey = surveyRepositoryPort.findSurveyById(id);
        if (existingSurvey == null) {
            throw new EntityNotFoundException("Survey not found");
        }
        existingSurvey.setTitle(survey.getTitle());
        existingSurvey.setDescription(survey.getDescription());
        existingSurvey.setCategory(survey.getCategory());
        existingSurvey.setQuestions(survey.getQuestions());
        return surveyRepositoryPort.saveSurvey(existingSurvey);
    }

    @Override
    public void deleteSurvey(UUID id) {
        surveyRepositoryPort.deleteSurveyById(id);
    }

    @Override
    public List<Survey> getSurveysByCategory(String category) {
        return surveyRepositoryPort.findSurveysByCategory(category);
    }

    public List<Survey> getAllSurveys() {
        return surveyRepositoryPort.findAllSurveys();
    }

}
