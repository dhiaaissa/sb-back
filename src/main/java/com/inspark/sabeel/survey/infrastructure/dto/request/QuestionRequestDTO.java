package com.inspark.sabeel.survey.infrastructure.dto.request;

import java.util.List;

public record QuestionRequestDTO(
    String value, Integer order, String type, List<OptionRequestDto> options) {}
