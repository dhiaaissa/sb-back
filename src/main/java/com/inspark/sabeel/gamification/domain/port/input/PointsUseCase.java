package com.inspark.sabeel.gamification.domain.port.input;

import com.inspark.sabeel.gamification.domain.model.Points;
import com.inspark.sabeel.users.domain.model.User;

import java.util.List;
import java.util.UUID;

public interface PointsUseCase {

  Points getUserPoints(UUID userId);

  List<Points> getAllUsersWithPoints();

  Points checkCubeForToday(UUID userId);

  void updateProfileCompletionPoints(UUID userId, int profileScore);

  Points initializeNewPoints(User user);

  Points calculateResourcesScore(Points points , int resourcesScore);
}
