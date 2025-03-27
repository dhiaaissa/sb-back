package com.inspark.sabeel.survey.infrastructure.dto.request;

import java.util.UUID;

public record OptionRequestDto(UUID id,
	String value, Integer order, Integer score) {}
