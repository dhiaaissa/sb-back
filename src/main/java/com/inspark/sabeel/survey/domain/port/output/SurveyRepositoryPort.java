package com.inspark.sabeel.survey.domain.port.output;

import com.inspark.sabeel.survey.domain.model.Survey;
import com.inspark.sabeel.survey.domain.model.SurveyCategory;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface SurveyRepositoryPort {
    Survey saveSurvey(Survey survey);

    Optional<Survey> findSurveyById(UUID id);

    void deleteSurveyById(UUID id);

    List<Survey> findSurveysByCategory(SurveyCategory category);

    List<Survey> findAllSurveys();
}
