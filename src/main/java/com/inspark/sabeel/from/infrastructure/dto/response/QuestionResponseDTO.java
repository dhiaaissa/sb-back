package com.inspark.sabeel.from.infrastructure.dto.response;

import java.util.List;
import java.util.UUID;


public record QuestionResponseDTO(
        UUID id,
        String value,
        String questionType,
        Integer questionOrder,
        List<AnswerOptionResponseDTO> answerOptions
) {
}