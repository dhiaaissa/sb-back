package com.inspark.sabeel.survey.infrastructure.dto.response;

import com.inspark.sabeel.survey.domain.enums.SurveyCategory;
import java.util.List;
import java.util.UUID;

public record SurveyResponseDTO(
        UUID id,
        String title,
        String description,
        SurveyCategory category,
        List<QuestionResponseForSurvey> questions) {}
