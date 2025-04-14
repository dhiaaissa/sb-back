package com.inspark.sabeel.survey.domain.port.input;

import com.inspark.sabeel.survey.domain.enums.SurveyCategory;
import com.inspark.sabeel.survey.domain.model.PsychologicalState;
import com.inspark.sabeel.survey.domain.model.Survey;
import java.util.List;
import java.util.UUID;

public interface SurveyUseCases {
  Survey createSurvey(Survey survey);

  Survey updateSurvey(UUID id, Survey survey);

  void deleteSurvey(UUID id);

  List<Survey> getSurveysByCategory(SurveyCategory category);

  List<Survey> getAllSurveys();

  PsychologicalState calculateState(UUID userId, UUID surveyId);

  PsychologicalState saveState(PsychologicalState state);

  void deleteQuestion(UUID surveyId, UUID questionId);

  void deleteOption(UUID surveyId, UUID questionId, UUID optionId);

  Survey getSurveyById(UUID id);

  Survey findLatestPsychologicalSurveyAnsweredByUser(UUID userId);

  void deleteAllSurveys();
}
