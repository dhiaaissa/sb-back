package com.inspark.sabeel.survey.domain.port.input;

import com.inspark.sabeel.survey.domain.model.UserAnswer;

import java.util.List;
import java.util.UUID;

public interface UserAnswerUseCases {

    void saveUserAnswers(List<UserAnswer> userAnswers);

    UserAnswer getUserAnswerById(UUID id);
}
