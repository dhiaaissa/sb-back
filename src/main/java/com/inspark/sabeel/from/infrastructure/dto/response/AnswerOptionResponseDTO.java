package com.inspark.sabeel.from.infrastructure.dto.response;

import java.util.List;
import java.util.UUID;

public record AnswerOptionResponseDTO(
        UUID id,
        List<String> options,
        String userValue,
        Integer answerOrder
) {
}
