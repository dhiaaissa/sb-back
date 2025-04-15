package com.inspark.sabeel.survey.domain.port.input;

import com.inspark.sabeel.gamification.domain.model.Points;
import com.inspark.sabeel.survey.domain.model.SurveyStatus;
import com.inspark.sabeel.survey.domain.model.UserAnswer;
import com.inspark.sabeel.survey.infrastructure.dto.request.AnswerDto;
import java.util.List;
import java.util.UUID;

public interface UserAnswerUseCases {

  Points saveUserAnswers(List<AnswerDto> answers, UUID surveyId, UUID userId);

  List<UserAnswer> findAnswersByUserId(UUID id);

  List<SurveyStatus> getSurveyStatusByUserId(UUID userId);
}
