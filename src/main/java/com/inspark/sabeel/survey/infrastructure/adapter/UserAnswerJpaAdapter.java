package com.inspark.sabeel.survey.infrastructure.adapter;

import com.inspark.sabeel.exception.NotFoundException;
import com.inspark.sabeel.survey.domain.model.Survey;
import com.inspark.sabeel.survey.domain.model.SurveyStatus;
import com.inspark.sabeel.survey.domain.model.UserAnswer;
import com.inspark.sabeel.survey.domain.port.output.UserAnswerRepositoryPort;
import com.inspark.sabeel.survey.infrastructure.dto.request.AnswerDto;
import com.inspark.sabeel.survey.infrastructure.entities.OptionsEntity;
import com.inspark.sabeel.survey.infrastructure.entities.QuestionEntity;
import com.inspark.sabeel.survey.infrastructure.entities.SurveyEntity;
import com.inspark.sabeel.survey.infrastructure.entities.UserAnswerEntity;
import com.inspark.sabeel.survey.infrastructure.mapper.UserAnswerMapper;
import com.inspark.sabeel.survey.infrastructure.repository.QuestionRepository;
import com.inspark.sabeel.survey.infrastructure.repository.SurveyRepository;
import com.inspark.sabeel.survey.infrastructure.repository.UserAnswerJpaRepository;
import com.inspark.sabeel.users.domain.model.User;
import com.inspark.sabeel.users.infrastructure.entity.UserEntity;
import com.inspark.sabeel.users.infrastructure.mapper.UserMapper;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
@Transactional
public class UserAnswerJpaAdapter implements UserAnswerRepositoryPort {

  private final UserAnswerJpaRepository userAnswerJpaRepository;
  private final UserAnswerMapper userAnswerMapper;
  private final UserMapper userMapper;
  private final QuestionRepository questionRepository;
  private final SurveyRepository surveyRepository;

  @Override
  public List<UserAnswer> saveUserAnswers(List<AnswerDto> answers, Survey survey, User user) {
    if (answers.isEmpty()) {
      throw new IllegalArgumentException("User answers cannot be empty");
    }
    UserEntity userEntity = userMapper.toUserEntity(user);
    SurveyEntity surveyEntity =
        surveyRepository
            .findById(survey.getId())
            .orElseThrow(
                () ->
                    new NotFoundException(
                        NotFoundException.NotFoundExceptionType.SURVEY_NOT_FOUND));
    List<UserAnswerEntity> userAnswerEntities =
        answers.stream()
            .flatMap(
                answer -> {
                  QuestionEntity questionEntity =
                      questionRepository
                          .findById(answer.questionId())
                          .orElseThrow(
                              () ->
                                  new NotFoundException(
                                      NotFoundException.NotFoundExceptionType.QUESTION_NOT_FOUND));

                  // Iterate over each option id given in the answer.
                  return answer.options().stream()
                      .map(
                          optionId -> {
                            OptionsEntity option =
                                questionEntity.getOptions().stream()
                                    .filter(opt -> opt.getId().equals(optionId))
                                    .findFirst()
                                    .orElseThrow(
                                        () ->
                                            new NotFoundException(
                                                NotFoundException.NotFoundExceptionType
                                                    .OPTION_NOT_FOUND));

                            UserAnswerEntity userAnswerEntity =
                                UserAnswerEntity.builder()
                                    .question(questionEntity)
                                    .user(userEntity)
                                    .option(option)
                                    .survey(surveyEntity)
                                    .build();
                            return this.userAnswerJpaRepository.save(userAnswerEntity);
                          });
                })
            .toList();

    return userAnswerEntities.stream()
        .map(userAnswerMapper::mapToUserAnswer)
        .collect(Collectors.toList());
  }

  @Override
  public List<UserAnswer> findAnswersByUserId(UUID id) {

    return userAnswerJpaRepository.findByUserId(id).stream()
        .map(userAnswerMapper::mapToUserAnswer)
        .toList();
  }

  @Override
  public List<UserAnswer> findAnswersByUserIdAndSurveyId(UUID userId, UUID surveyId) {
    return userAnswerJpaRepository.findByUser_IdAndQuestion_Survey_Id(userId, surveyId).stream()
        .map(userAnswerMapper::mapToUserAnswer)
        .collect(Collectors.toList());
  }
}
