package com.inspark.sabeel.survey.domain.service;

import com.inspark.sabeel.exception.NotFoundException;
import com.inspark.sabeel.survey.domain.model.Survey;
import com.inspark.sabeel.survey.domain.model.UserAnswer;
import com.inspark.sabeel.survey.domain.port.input.UserAnswerUseCases;
import com.inspark.sabeel.survey.domain.port.output.QuestionRepositoryPort;
import com.inspark.sabeel.survey.domain.port.output.SurveyRepositoryPort;
import com.inspark.sabeel.survey.domain.port.output.UserAnswerRepositoryPort;
import com.inspark.sabeel.survey.infrastructure.dto.request.AnswerDto;
import com.inspark.sabeel.users.domain.model.User;
import com.inspark.sabeel.users.infrastructure.adapter.persistence.UserJpaAdapter;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserAnswerService implements UserAnswerUseCases {

  private final UserAnswerRepositoryPort userAnswerRepositoryPort;
  private final SurveyRepositoryPort surveyRepositoryPort;
  private final QuestionRepositoryPort questionRepositoryPort;
  private final UserJpaAdapter userJpaAdapter;

  @Override
  public void saveUserAnswers(List<AnswerDto> answers, UUID surveyId, UUID userId) {
    User user =
        userJpaAdapter
            .findById(userId)
            .orElseThrow(
                () ->
                    new NotFoundException(NotFoundException.NotFoundExceptionType.USER_NOT_FOUND));

    Survey survey =
        surveyRepositoryPort
            .findSurveyById(surveyId)
            .orElseThrow(
                () ->
                    new NotFoundException(
                        NotFoundException.NotFoundExceptionType.SURVEY_NOT_FOUND));

    userAnswerRepositoryPort.saveUserAnswers(answers, survey, user);
  }

  @Override
  public List<UserAnswer> findAnswersByUserId(UUID id) {
    return userAnswerRepositoryPort.findAnswersByUserId(id);
  }
}
