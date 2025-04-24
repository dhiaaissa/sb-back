package com.inspark.sabeel.survey.domain.service;

import static com.inspark.sabeel.survey.domain.enums.SurveyCategory.Psychology;

import com.inspark.sabeel.exception.BadRequestException;
import com.inspark.sabeel.exception.NotFoundException;
import com.inspark.sabeel.partners.domain.enums.StressLevel;
import com.inspark.sabeel.survey.domain.enums.SurveyCategory;
import com.inspark.sabeel.survey.domain.model.*;
import com.inspark.sabeel.survey.domain.port.input.SurveyUseCases;
import com.inspark.sabeel.survey.domain.port.output.PsychologicalStateRepositoryPort;
import com.inspark.sabeel.survey.domain.port.output.QuestionRepositoryPort;
import com.inspark.sabeel.survey.domain.port.output.SurveyRepositoryPort;
import com.inspark.sabeel.survey.domain.port.output.UserAnswerRepositoryPort;
import com.inspark.sabeel.users.domain.model.User;
import com.inspark.sabeel.users.domain.port.output.Users;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SurveyService implements SurveyUseCases {
  private final SurveyRepositoryPort surveyRepositoryPort;
  private final UserAnswerRepositoryPort userAnswerRepositoryPort;
  private final QuestionRepositoryPort questionRepositoryPort;
  private final PsychologicalStateRepositoryPort psychologicalStateRepositoryPort;
  private final Users users;

  @Override
  public Survey createSurvey(Survey survey) {
    return surveyRepositoryPort.saveSurvey(survey);
  }

  @Override
  public Survey updateSurvey(UUID id, Survey survey) {
    Survey existingSurvey =
        surveyRepositoryPort
            .findSurveyById(id)
            .orElseThrow(
                () ->
                    new NotFoundException(
                        NotFoundException.NotFoundExceptionType.SURVEY_NOT_FOUND, id));

    existingSurvey.setTitle(survey.getTitle());
    existingSurvey.setDescription(survey.getDescription());
    existingSurvey.setCategory(survey.getCategory());
    existingSurvey.setQuestions(survey.getQuestions());
    return surveyRepositoryPort.saveSurvey(existingSurvey);
  }

  @Override
  public void deleteSurvey(UUID id) {
    surveyRepositoryPort.deleteSurveyById(id);
  }

  @Override
  public List<Survey> getSurveysByCategory(SurveyCategory category) {
    if (!EnumSet.allOf(SurveyCategory.class).contains(category)) {
      throw new BadRequestException(BadRequestException.BadRequestExceptionType.INVALID_CATEGORY);
    }
    return surveyRepositoryPort.findSurveysByCategory(category);
  }

  public List<Survey> getAllSurveys() {
    return surveyRepositoryPort.findAllSurveys();
  }

  @Override
  public PsychologicalState calculateState(UUID userId, UUID surveyId) {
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
                        NotFoundException.NotFoundExceptionType.SURVEY_NOT_FOUND, surveyId));

    if (!survey.getCategory().equals(Psychology)) {
      throw new BadRequestException(BadRequestException.BadRequestExceptionType.INVALID_SURVEY);
    }

    List<UserAnswer> userAnswers =
        userAnswerRepositoryPort.findAnswersByUserIdAndSurveyId(userId, surveyId);

    if (userAnswers == null || userAnswers.isEmpty()) {
      throw new BadRequestException(BadRequestException.BadRequestExceptionType.NO_ANSWERS);
    }
    List<Question> questions = survey.getQuestions();
    if (questions == null || questions.isEmpty()) {
      throw new BadRequestException(BadRequestException.BadRequestExceptionType.NO_QUESTIONS);
    }

    Map<UUID, Integer> maxScoresPerQuestion =
        questions.stream()
            .collect(
                Collectors.toMap(
                    Question::getId,
                    question ->
                        question.getOptions().stream().mapToInt(Option::getScore).max().orElse(0)));

    int totalScore = 0;
    int maxPossibleScore = 0;

    for (UserAnswer answer : userAnswers) {
      UUID questionId = answer.getQuestion().getId();
      Option selectedOption = answer.getOption();

      totalScore += selectedOption.getScore();

      maxPossibleScore += maxScoresPerQuestion.get(questionId);
    }

    double normalizedScore = Math.round(((double) totalScore / maxPossibleScore) * 10000) / 100.0;
    StressLevel stressLevel = determineState(normalizedScore);

    return new PsychologicalState(normalizedScore, stressLevel, totalScore, maxPossibleScore, user);
  }

  @Override
  public PsychologicalState saveState(PsychologicalState state) {
    return psychologicalStateRepositoryPort.saveState(state);
  }

  private StressLevel determineState(double normalizedScore) {
    if (normalizedScore >= 80) {
      return StressLevel.HIGH_STRESS;
    } else if (normalizedScore >= 40) {
      return StressLevel.MODERATE_STRESS;
    } else {
      return StressLevel.LOW_STRESS;
    }
  }

  @Override
  public void deleteQuestion(UUID surveyId, UUID questionId) {
    Survey survey =
        surveyRepositoryPort
            .findSurveyById(surveyId)
            .orElseThrow(
                () ->
                    new NotFoundException(
                        NotFoundException.NotFoundExceptionType.SURVEY_NOT_FOUND, surveyId));

    Question question =
        questionRepositoryPort
            .findQuestionById(questionId)
            .orElseThrow(
                () ->
                    new NotFoundException(
                        NotFoundException.NotFoundExceptionType.QUESTION_NOT_FOUND, questionId));

    survey.getQuestions().removeIf(q -> q.getId().equals(question.getId()));
    surveyRepositoryPort.saveSurvey(survey);
  }

  @Override
  public void deleteOption(UUID surveyId, UUID questionId, UUID optionId) {
    Survey survey =
        surveyRepositoryPort
            .findSurveyById(surveyId)
            .orElseThrow(
                () ->
                    new NotFoundException(
                        NotFoundException.NotFoundExceptionType.SURVEY_NOT_FOUND, surveyId));

    Question question =
        questionRepositoryPort
            .findQuestionById(questionId)
            .orElseThrow(
                () ->
                    new NotFoundException(
                        NotFoundException.NotFoundExceptionType.QUESTION_NOT_FOUND, questionId));

    question.getOptions().removeIf(option -> option.getId().equals(optionId));
    questionRepositoryPort.saveQuestion(question);
  }

  @Override
  public Survey getSurveyById(UUID id) {
    return surveyRepositoryPort
        .findSurveyById(id)
        .orElseThrow(
            () ->
                new NotFoundException(
                    NotFoundException.NotFoundExceptionType.SURVEY_NOT_FOUND, id));
  }

  @Override
  public Survey findLatestPsychologicalSurveyAnsweredByUser(UUID userId) {

    return surveyRepositoryPort.findLatestPsychologicalSurveyAnsweredByUser(userId);
  }

  @Override
  public void deleteAllSurveys() {
    surveyRepositoryPort.deleteAllSurveys();
  }
}
