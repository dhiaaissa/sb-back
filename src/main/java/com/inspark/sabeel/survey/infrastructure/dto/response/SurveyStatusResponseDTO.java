package com.inspark.sabeel.survey.infrastructure.dto.response;

import com.inspark.sabeel.survey.domain.enums.SurveyStatusType;

public record SurveyStatusResponseDTO(SurveyStatusType status, SurveyOnlyResponseDTO survey) {}
