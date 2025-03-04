package com.inspark.sabeel.survey.domain.port.input;

import com.inspark.sabeel.survey.domain.model.Survey;

import java.util.List;
import java.util.UUID;

public interface SurveyUseCases {
    Survey createSurvey(Survey survey);

    Survey updateSurvey(UUID id, Survey survey);

    void deleteSurvey(UUID id);

    List<Survey> getSurveysByCategory(String category);

    List<Survey> getAllSurveys();
}
