package com.inspark.sabeel.survey.domain.port.input;

import com.inspark.sabeel.survey.domain.model.PsychologicalState;
import com.inspark.sabeel.survey.domain.model.Survey;
import com.inspark.sabeel.survey.domain.model.SurveyCategory;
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
}
