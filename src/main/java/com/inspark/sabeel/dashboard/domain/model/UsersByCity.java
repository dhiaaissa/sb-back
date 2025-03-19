package com.inspark.sabeel.dashboard.domain.model;

import java.util.List;

public record UsersByCity(List<String> cities, List<Integer> usersCount) {}
