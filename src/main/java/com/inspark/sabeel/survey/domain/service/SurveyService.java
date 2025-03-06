package com.inspark.sabeel.survey.domain.service;

import com.inspark.sabeel.exception.NotFoundException;
import com.inspark.sabeel.survey.domain.model.Survey;
import com.inspark.sabeel.survey.domain.port.input.SurveyUseCases;
import com.inspark.sabeel.survey.domain.port.output.SurveyRepositoryPort;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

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
        Survey existingSurvey = surveyRepositoryPort
                .findSurveyById(id)
                .orElseThrow(() -> new NotFoundException(NotFoundException.NotFoundExceptionType.SURVEY_NOT_FOUND, id));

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
