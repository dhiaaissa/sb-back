package com.inspark.sabeel.from.infrastructure.dto.request;

import java.util.UUID;

public record AnswerDTO(
        String value,
        Integer optionOrder
) {
    public AnswerDTO(UUID id, String value) {
        this(value, null);

    }
}
