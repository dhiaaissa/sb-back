package com.inspark.sabeel.survey.domain.port.output;

import com.inspark.sabeel.survey.domain.model.UserAnswer;

import java.util.List;
import java.util.UUID;

public interface UserAnswerRepositoryPort {
    void saveUserAnswers(List<UserAnswer> userAnswers);

    UserAnswer findUserAnswerById(UUID id);
}
