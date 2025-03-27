package com.inspark.sabeel.survey.infrastructure.dto.request;

import com.inspark.sabeel.survey.domain.enums.QuestionType;

import java.util.List;
import java.util.UUID;

public record QuestionRequestDTO(UUID id,
								 String value, Integer order, QuestionType type, List<OptionRequestDto> options) {}
