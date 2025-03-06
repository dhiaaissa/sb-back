package com.inspark.sabeel.survey.infrastructure.dto.response;

import java.util.UUID;

public record AnswerResponseDto(
    UUID id, UserAnswerResponseDto user, QuestionResponseDto question, OptionDto option) {}
