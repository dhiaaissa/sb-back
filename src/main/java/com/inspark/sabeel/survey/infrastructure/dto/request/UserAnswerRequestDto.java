package com.inspark.sabeel.survey.infrastructure.dto.request;

import java.util.List;
import java.util.UUID;

public record UserAnswerRequestDto(
        UUID userId,
        UUID surveyId,
        List<QuestionRequestDTO> questions
) {
}