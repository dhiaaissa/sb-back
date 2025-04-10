package com.inspark.sabeel.survey.domain.service;

import com.inspark.sabeel.exception.NotFoundException;
import com.inspark.sabeel.gamification.domain.constant.EarnedPoints;
import com.inspark.sabeel.gamification.domain.model.Points;
import com.inspark.sabeel.gamification.domain.port.output.PointsRepositoryPort;
import com.inspark.sabeel.gamification.domain.service.PointsService;
import com.inspark.sabeel.survey.domain.enums.SurveyStatusType;
import com.inspark.sabeel.survey.domain.model.Survey;
import com.inspark.sabeel.survey.domain.model.SurveyStatus;
import com.inspark.sabeel.survey.domain.model.UserAnswer;
import com.inspark.sabeel.survey.domain.port.input.UserAnswerUseCases;
import com.inspark.sabeel.survey.domain.port.output.SurveyRepositoryPort;
import com.inspark.sabeel.survey.domain.port.output.UserAnswerRepositoryPort;
import com.inspark.sabeel.survey.infrastructure.dto.request.AnswerDto;
import com.inspark.sabeel.users.domain.model.User;
import com.inspark.sabeel.users.domain.port.input.UserUseCases;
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
  private final PointsRepositoryPort pointsRepositoryPort;

  @Override
  public List<UserAnswer> saveUserAnswers(List<AnswerDto> answers, UUID surveyId, UUID userId) {
    // Fetch the user
    User user =
        users
            .findById(userId)
            .orElseThrow(
                () ->
                    new NotFoundException(
                        NotFoundException.NotFoundExceptionType.USER_NOT_FOUND, userId));

    // Fetch the survey
    Survey survey =
        surveyRepositoryPort
            .findSurveyById(surveyId)
            .orElseThrow(
                () ->
                    new NotFoundException(
                        NotFoundException.NotFoundExceptionType.SURVEY_NOT_FOUND));

    // Check if this is the user's first answer to the survey
    boolean isFirstAnswer =
        userAnswerRepositoryPort
            .findAnswersByUserIdAndSurveyId(user.getId(), survey.getId())
            .isEmpty();

    // Fetch the user's points or initialize if not found
    Points points =
        pointsRepositoryPort
            .findPointsByUserId(user.getId())
            .orElseGet(() -> new Points(user, 0, 0, 0, 0));

    // If it's the first answer, award survey completion points
    if (isFirstAnswer) {
      int surveyPoints = EarnedPoints.SURVEY_COMPLETION_POINTS;
      points.setSurveyPoints(points.getSurveyPoints() + surveyPoints);

      // Recalculate total points
      points.setTotalPoints(
          points.getProfileCompletionPoints()
              + points.getSurveyPoints()
              + points.getDailyChallengePoints());

      // Save the updated points
      pointsRepositoryPort.savePoints(points);
    }

    // Save the user's answers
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
                  hasAnswered ? SurveyStatusType.DONE : SurveyStatusType.PENDING;
              return new SurveyStatus(status, survey);
            })
        .collect(Collectors.toList());
  }
}
