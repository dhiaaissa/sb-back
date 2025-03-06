package com.inspark.sabeel.survey.infrastructure.dto.response;

public record PsychologicalStateResponseDTO(
    double score,
    String stateDescription,
    int totalScore,
    int maxPossibleScore,
    UserAnswerResponseDto user) {}
