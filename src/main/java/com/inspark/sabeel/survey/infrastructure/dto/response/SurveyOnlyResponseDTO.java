package com.inspark.sabeel.survey.infrastructure.dto.response;

import com.inspark.sabeel.survey.domain.enums.SurveyCategory;

public record SurveyOnlyResponseDTO(String title, String description, SurveyCategory category) {}
