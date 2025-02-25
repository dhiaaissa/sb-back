package com.inspark.sabeel.matching.domain.service;

import com.inspark.sabeel.users.domain.model.User;

public interface ScoringStrategy<T> {
  double calculateScore(User user, T item);
}
