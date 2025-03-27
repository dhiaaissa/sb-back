package com.inspark.sabeel.survey.infrastructure.dto.request;

import com.inspark.sabeel.survey.domain.enums.SurveyCategory;
import java.util.List;
import java.util.UUID;

public record SurveyRequestDTO(
	UUID id,
    String title,
    String description,
    SurveyCategory category,
    List<QuestionRequestDTO> questions) {}
