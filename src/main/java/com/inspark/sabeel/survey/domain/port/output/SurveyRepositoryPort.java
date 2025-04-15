package com.inspark.sabeel.survey.domain.port.output;

import com.inspark.sabeel.survey.domain.enums.SurveyCategory;
import com.inspark.sabeel.survey.domain.model.Survey;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface SurveyRepositoryPort {
  Survey saveSurvey(Survey survey);

  Optional<Survey> findSurveyById(UUID id);

  void deleteSurveyById(UUID id);

  List<Survey> findSurveysByCategory(SurveyCategory category);

  List<Survey> findAllSurveys();

    Survey findLatestPsychologicalSurveyAnsweredByUser(UUID userId);


  void deleteAllSurveys();
}
