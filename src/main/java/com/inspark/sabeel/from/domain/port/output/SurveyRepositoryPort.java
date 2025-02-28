package com.inspark.sabeel.from.domain.port.output;

import com.inspark.sabeel.from.domain.model.Survey;

import java.util.UUID;

public interface SurveyRepositoryPort {
    Survey saveSurvey(Survey survey);

    Survey findSurveyById(UUID id);

    void deleteSurveyById(UUID id);
}
