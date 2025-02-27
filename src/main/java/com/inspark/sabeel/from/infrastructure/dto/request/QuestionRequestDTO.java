package com.inspark.sabeel.from.infrastructure.dto.request;

import java.util.List;

public record QuestionRequestDTO(
        String value,
        Integer order,
        List<AnswerOptionRequestDTO> answerOptions
) {
}
