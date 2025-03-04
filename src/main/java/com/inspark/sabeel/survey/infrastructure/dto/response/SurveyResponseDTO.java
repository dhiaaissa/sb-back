package com.inspark.sabeel.survey.infrastructure.dto.response;

import java.util.List;
import java.util.UUID;

public record SurveyResponseDTO(
    UUID id,
    String title,
    String description,
    String category,
    List<QuestionResponseForSurvey> questions) {}
