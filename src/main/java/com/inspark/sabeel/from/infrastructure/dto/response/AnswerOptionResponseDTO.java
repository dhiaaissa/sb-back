package com.inspark.sabeel.from.infrastructure.dto.response;

import com.inspark.sabeel.from.infrastructure.dto.request.AnswerDTO;

import java.util.List;
import java.util.UUID;


public record AnswerOptionResponseDTO(
        UUID id,
        List<AnswerDTO> options
) {
}
