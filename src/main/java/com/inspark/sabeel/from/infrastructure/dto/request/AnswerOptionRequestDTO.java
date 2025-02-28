package com.inspark.sabeel.from.infrastructure.dto.request;

import java.util.List;


public record AnswerOptionRequestDTO(
        List<AnswerDTO> options
) {
}
