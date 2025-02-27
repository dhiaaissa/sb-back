package com.inspark.sabeel.from.infrastructure.dto.request;

import java.util.List;

public record SurveyRequestDTO(
        String title,
        String description,
        String category,
        List<QuestionRequestDTO> questions
) {
}
