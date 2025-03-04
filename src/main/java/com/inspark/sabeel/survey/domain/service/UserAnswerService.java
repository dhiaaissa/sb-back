package com.inspark.sabeel.survey.domain.service;

import com.inspark.sabeel.survey.domain.model.Question;
import com.inspark.sabeel.survey.domain.model.Survey;
import com.inspark.sabeel.survey.domain.model.UserAnswer;
import com.inspark.sabeel.survey.domain.port.input.UserAnswerUseCases;
import com.inspark.sabeel.survey.domain.port.output.QuestionRepositoryPort;
import com.inspark.sabeel.survey.domain.port.output.SurveyRepositoryPort;
import com.inspark.sabeel.survey.domain.port.output.UserAnswerRepositoryPort;
import com.inspark.sabeel.users.infrastructure.adapter.persistence.UserJpaAdapter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserAnswerService implements UserAnswerUseCases {

    private final UserAnswerRepositoryPort userAnswerRepositoryPort;
    private final SurveyRepositoryPort surveyRepositoryPort;
    private final QuestionRepositoryPort questionRepositoryPort;
    private final UserJpaAdapter userJpaAdapter;

    @Override
    public void saveUserAnswers(List<UserAnswer> userAnswers) {
        UUID userId = userAnswers.get(0).getUserId();
        if (userJpaAdapter.findById(userId).isEmpty()) {
            throw new RuntimeException("User not authorized");
        }

        Survey survey = surveyRepositoryPort.findSurveyById(userAnswers.get(0).getSurveyId());
        if (survey == null) {
            throw new RuntimeException("Survey not found");
        }

        userAnswers.forEach(userAnswer -> {
            userAnswer.getQuestions().forEach(question -> {
                question.setSurvey(survey);
            });
            userAnswer.getOptions().forEach(option -> {
                Question question = questionRepositoryPort.findQuestionBySurveyIdAndOrder(userAnswer.getSurveyId(), option.getOrder());
                if (question == null) {
                    throw new RuntimeException("Question not found");
                }
                option.setQuestion(question);
            });
        });

        userAnswerRepositoryPort.saveUserAnswers(userAnswers);
    }

    @Override
    public UserAnswer getUserAnswerById(UUID id) {
        return userAnswerRepositoryPort.findUserAnswerById(id);
    }
}