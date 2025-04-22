package com.inspark.sabeel.gamification.infra.dto.Response;

import com.inspark.sabeel.users.infrastructure.dto.response.SimpleUserResponseDto;
import java.util.Date;

public record PointsResponseDTO(
    SimpleUserResponseDto user,
    int surveyPoints,
    int pointsPerSurvey,
    int profileCompletionPoints,
    int dailyChallengePoints,
    Boolean isJourneyCheckedIn,
    Date dailyCheckout,
    int streakOfDays,
    int totalPoints) {}
