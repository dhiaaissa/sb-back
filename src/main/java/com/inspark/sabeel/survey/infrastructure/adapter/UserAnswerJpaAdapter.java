package com.inspark.sabeel.survey.infrastructure.adapter;

import com.inspark.sabeel.survey.domain.model.Survey;
import com.inspark.sabeel.survey.domain.model.UserAnswer;
import com.inspark.sabeel.survey.domain.port.output.QuestionRepositoryPort;
import com.inspark.sabeel.survey.domain.port.output.SurveyRepositoryPort;
import com.inspark.sabeel.survey.domain.port.output.UserAnswerRepositoryPort;
import com.inspark.sabeel.survey.infrastructure.entities.OptionsEntity;
import com.inspark.sabeel.survey.infrastructure.entities.UserAnswerEntity;
import com.inspark.sabeel.survey.infrastructure.mapper.UserAnswerMapper;
import com.inspark.sabeel.survey.infrastructure.repository.UserAnswerJpaRepository;
import com.inspark.sabeel.users.infrastructure.adapter.persistence.UserJpaAdapter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
@Transactional
public class UserAnswerJpaAdapter implements UserAnswerRepositoryPort {

    private final UserAnswerJpaRepository userAnswerJpaRepository;
    private final UserAnswerMapper userAnswerMapper;
    private final QuestionRepositoryPort questionRepositoryPort;
    private final SurveyRepositoryPort surveyRepositoryPort;
    private final UserJpaAdapter userJpaAdapter;

    @Override
    public void saveUserAnswers(List<UserAnswer> userAnswers) {
        if (userAnswers.isEmpty()) {
            throw new IllegalArgumentException("User answers cannot be empty");
        }

        UUID userId = userAnswers.get(0).getUserId();
        if (userJpaAdapter.findById(userId).isEmpty()) {
            throw new RuntimeException("User not authorized");
        }

        UUID surveyId = userAnswers.get(0).getSurveyId();
        Survey survey = surveyRepositoryPort.findSurveyById(surveyId);
        if (survey == null) {
            throw new RuntimeException("Survey not found");
        }

        // Map UserAnswer to UserAnswerEntity with survey_id
        List<UserAnswerEntity> userAnswerEntities = userAnswers.stream()
                .map(userAnswer -> {
                    UserAnswerEntity entity = userAnswerMapper.mapToUserAnswerEntity(userAnswer);
                    entity.setSurveyId(surveyId);

                    // Set the question and option entities
                    if (userAnswer.getOption() != null) {
                        OptionsEntity optionEntity = userAnswerMapper.mapToOptionEntity(userAnswer.getOption());
                        optionEntity.setQuestion(questionRepositoryPort.findQuestionById(userAnswer.getQuestionId()));
                        entity.setOption(optionEntity);
                    }

                    return entity;
                })
                .collect(Collectors.toList());

        userAnswerJpaRepository.saveAll(userAnswerEntities);
    }

    @Override
    public UserAnswer findUserAnswerById(UUID id) {
        UserAnswerEntity entity = userAnswerJpaRepository.findById(id).orElseThrow(() -> new RuntimeException("UserAnswer not found"));
        return userAnswerMapper.mapToUserAnswer(entity, new CycleAvoidingMappingContext());
    }
}