package com.inspark.sabeel.survey.infrastructure.dto.response;

import com.inspark.sabeel.partners.domain.enums.StressLevel;

public record PsychologicalStateResponseDTO(
    double score,
    StressLevel stressLevel,
    int totalScore,
    int maxPossibleScore,
    UserResponseDto user) {}
