package com.inspark.sabeel.survey.infrastructure.dto.response;

import java.util.UUID;

public record UserAnswerResponseDto(
    UUID id, String email, String fullName, String firstName, String lastName) {}
