package com.inspark.sabeel.survey.domain.service;

import com.inspark.sabeel.exception.NotFoundException;
import com.inspark.sabeel.gamification.domain.constant.EarnedPoints;
import com.inspark.sabeel.gamification.domain.model.Points;
import com.inspark.sabeel.gamification.domain.port.input.PointsUseCase;
import com.inspark.sabeel.gamification.domain.port.output.PointsRepositoryPort;
import com.inspark.sabeel.survey.domain.enums.SurveyStatusType;
import com.inspark.sabeel.survey.domain.model.Survey;
import com.inspark.sabeel.survey.domain.model.SurveyStatus;
import com.inspark.sabeel.survey.domain.model.UserAnswer;
import com.inspark.sabeel.survey.domain.port.input.UserAnswerUseCases;
import com.inspark.sabeel.survey.domain.port.output.SurveyRepositoryPort;
import com.inspark.sabeel.survey.domain.port.output.UserAnswerRepositoryPort;
import com.inspark.sabeel.survey.infrastructure.dto.request.AnswerDto;
import com.inspark.sabeel.users.domain.model.User;
import com.inspark.sabeel.users.domain.port.output.Users;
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
  private final PointsRepositoryPort pointsRepositoryPort;
  private final PointsUseCase pointsUseCase;

  @Override
  public Points saveUserAnswers(List<AnswerDto> answers, UUID surveyId, UUID userId) {
    User user =
        users
            .findById(userId)
            .orElseThrow(
                () ->
                    new NotFoundException(
                        NotFoundException.NotFoundExceptionType.USER_NOT_FOUND, userId));

    Survey survey =
        surveyRepositoryPort
            .findSurveyById(surveyId)
            .orElseThrow(
                () ->
                    new NotFoundException(
                        NotFoundException.NotFoundExceptionType.SURVEY_NOT_FOUND));

    boolean isFirstAnswer =
        userAnswerRepositoryPort
            .findAnswersByUserIdAndSurveyId(user.getId(), survey.getId())
            .isEmpty();

    Points points =
        pointsRepositoryPort
            .findPointsByUserId(user.getId())
            .orElseGet(() -> pointsUseCase.initializeNewPoints(user));

    if (isFirstAnswer) {
      int completedSurvey = survey.getQuestions().size() * EarnedPoints.POINTS_PER_SURVEY_QUESTION;
      points.setSurveyPoints(points.getSurveyPoints() + completedSurvey);
      points.setPointsPerSurvey(completedSurvey);
    }

    points.setTotalPoints(
        points.getProfileCompletionPoints()
            + points.getSurveyPoints()
            + points.getDailyChallengePoints());

    userAnswerRepositoryPort.saveUserAnswers(answers, survey, user);
    pointsRepositoryPort.save(points);
    return points;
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
                  hasAnswered ? SurveyStatusType.DONE : SurveyStatusType.PENDING;
              return new SurveyStatus(status, survey);
            })
        .collect(Collectors.toList());
  }
}
