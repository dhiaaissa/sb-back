package com.inspark.sabeel.survey.domain.port.output;

import com.inspark.sabeel.survey.domain.model.Question;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface QuestionRepositoryPort {

    Question findQuestionBySurveyIdAndOrder(UUID surveyId, Integer order);

    List<Question> findQuestionsBySurveyId(UUID surveyId);

    Optional<Question> findQuestionById(UUID questionId);

    Question saveQuestion(Question question);
}
