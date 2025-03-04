package com.inspark.sabeel.survey.infrastructure.dto.response;

import java.util.List;
import java.util.UUID;

public record QuestionResponseDto(UUID id, String value, String type, Integer order) {}
