package com.inspark.sabeel.gamification.infra.dto.Response;

import com.inspark.sabeel.users.infrastructure.dto.response.SimpleUserResponseDto;

public record PointsResponseDTO(
    SimpleUserResponseDto user,
    int surveyPoints,
    int pointsPerSurvey,
    int profileCompletionPoints,
    int dailyChallengePoints,
    int totalPoints) {}
