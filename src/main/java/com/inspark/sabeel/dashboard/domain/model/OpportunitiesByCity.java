package com.inspark.sabeel.dashboard.domain.model;

import java.util.List;

public record OpportunitiesByCity(List<String> cities, OpportunitiesCount opportunities) {

    public record OpportunitiesCount(List<Integer> jobOffers, List<Integer> trainings) {}
}
