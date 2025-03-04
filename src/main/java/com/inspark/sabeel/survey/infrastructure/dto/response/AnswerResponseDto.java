package com.inspark.sabeel.survey.infrastructure.dto.response;

import java.util.UUID;

public record AnswerResponseDto(
    UUID id, UserAnswerDto user, QuestionResponseDto question, OptionDto option) {}
