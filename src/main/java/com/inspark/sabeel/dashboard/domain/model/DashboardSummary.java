package com.inspark.sabeel.dashboard.domain.model;

public record DashboardSummary(
        Long jobOffersCount, Long trainingsCount, Long usersCount, Long partnersCount, Double matchingPercentage) {}
