package com.inspark.sabeel.survey.domain.port.output;

import com.inspark.sabeel.survey.domain.model.Survey;
import com.inspark.sabeel.survey.domain.model.SurveyStatus;
import com.inspark.sabeel.survey.domain.model.UserAnswer;
import com.inspark.sabeel.survey.infrastructure.dto.request.AnswerDto;
import com.inspark.sabeel.users.domain.model.User;
import java.util.List;
import java.util.UUID;

public interface UserAnswerRepositoryPort {
  List<UserAnswer> saveUserAnswers(List<AnswerDto> answers, Survey survey, User user);

  List<UserAnswer> findAnswersByUserId(UUID id);

  List<UserAnswer> findAnswersByUserIdAndSurveyId(UUID userId, UUID surveyId);
}
