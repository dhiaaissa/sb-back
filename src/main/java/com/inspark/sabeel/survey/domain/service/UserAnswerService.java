package com.inspark.sabeel.survey.domain.service;

import com.inspark.sabeel.exception.NotFoundException;
import com.inspark.sabeel.survey.domain.enums.SurveyStatusType;
import com.inspark.sabeel.survey.domain.model.Survey;
import com.inspark.sabeel.survey.domain.model.SurveyStatus;
import com.inspark.sabeel.survey.domain.model.UserAnswer;
import com.inspark.sabeel.survey.domain.port.input.UserAnswerUseCases;
import com.inspark.sabeel.survey.domain.port.output.SurveyRepositoryPort;
import com.inspark.sabeel.survey.domain.port.output.UserAnswerRepositoryPort;
import com.inspark.sabeel.survey.infrastructure.dto.request.AnswerDto;
import com.inspark.sabeel.survey.infrastructure.dto.response.SurveyStatusResponseDTO;
import com.inspark.sabeel.users.domain.model.User;
import com.inspark.sabeel.users.domain.port.output.Users;
import com.inspark.sabeel.users.infrastructure.adapter.persistence.UserJpaAdapter;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserAnswerService implements UserAnswerUseCases {

  private final UserAnswerRepositoryPort userAnswerRepositoryPort;
  private final SurveyRepositoryPort surveyRepositoryPort;
  private final Users users;
  private final UserJpaAdapter userJpaAdapter;

  @Override
  public List<UserAnswer> saveUserAnswers(List<AnswerDto> answers, UUID surveyId, UUID userId) {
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

    return userAnswerRepositoryPort.saveUserAnswers(answers, survey, user);
  }

  @Override
  public List<UserAnswer> findAnswersByUserId(UUID id) {
    return userAnswerRepositoryPort.findAnswersByUserId(id);
  }

  @Override
  public List<SurveyStatus> getSurveyStatusByUserId(UUID userId) {
    User user =
        users
            .findById(userId)
            .orElseThrow(
                () ->
                    new NotFoundException(
                        NotFoundException.NotFoundExceptionType.USER_NOT_FOUND, userId));

    List<Survey> surveys = surveyRepositoryPort.findAllSurveys();

    return surveys.stream()
        .map(
            survey -> {
              boolean hasAnswered =
                  userAnswerRepositoryPort
                      .findAnswersByUserIdAndSurveyId(userId, survey.getId())
                      .stream()
                      .anyMatch(userAnswer -> userAnswer.getOption() != null);
              SurveyStatusType status =
                  hasAnswered ? SurveyStatusType.DONE : SurveyStatusType.NOT_DONE;
              return new SurveyStatus(status, survey);
            })
        .collect(Collectors.toList());
  }
}
