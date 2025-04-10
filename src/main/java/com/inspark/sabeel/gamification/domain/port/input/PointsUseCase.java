package com.inspark.sabeel.gamification.domain.port.input;

import com.inspark.sabeel.gamification.domain.model.Points;
import java.util.List;
import java.util.UUID;

public interface PointsUseCase {

  Points getUserPoints(UUID userId);

  List<Points> getAllUsersWithPoints();
}
