package com.inspark.sabeel.survey.infrastructure.dto.request;

import com.inspark.sabeel.survey.domain.model.SurveyCategory;
import java.util.List;

public record SurveyRequestDTO(
        String title, String description, SurveyCategory category, List<QuestionRequestDTO> questions) {}
