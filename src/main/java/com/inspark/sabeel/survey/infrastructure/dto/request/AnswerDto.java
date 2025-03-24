package com.inspark.sabeel.survey.infrastructure.dto.request;

import java.util.List;
import java.util.UUID;

public record AnswerDto(UUID questionId, List<UUID> options) {}
