package com.inspark.sabeel.survey.infrastructure.dto.response;

import com.inspark.sabeel.survey.infrastructure.dto.request.QuestionRequestDTO;

import java.util.List;
import java.util.UUID;

public record UserAnswerResponseDto(
        UUID id,
        UUID userId,
        UUID surveyId,
        List<QuestionRequestDTO> questions
) {
}