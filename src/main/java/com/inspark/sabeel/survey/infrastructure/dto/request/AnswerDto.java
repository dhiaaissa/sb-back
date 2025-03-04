package com.inspark.sabeel.survey.infrastructure.dto.request;

import java.util.UUID;

public record AnswerDto(UUID questionId, UUID optionId) {}
