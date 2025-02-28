package com.inspark.sabeel.survey.domain.port.input;

import com.inspark.sabeel.survey.domain.model.Survey;

import java.util.UUID;

public interface SurveyUseCases {
  Survey createSurvey(Survey survey);

  Survey updateSurvey(UUID id, Survey survey);

  void deleteSurvey(UUID id);
}
