package com.inspark.sabeel.survey.infrastructure.dto.request;

import com.inspark.sabeel.survey.domain.enums.QuestionType;

import java.util.List;

public record QuestionRequestDTO(
    String value,
	Integer order,
	QuestionType type,
	List<OptionRequestDto> options) {}
