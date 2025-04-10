package com.inspark.sabeel.gamification.domain.port.output;

import com.inspark.sabeel.gamification.domain.model.Points;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PointsRepositoryPort {
  Points savePoints(Points points);

  Optional<Points> findPointsByUserId(UUID userId);

  List<Points> findAllUsersWithPoints();
}
