package com.inspark.sabeel.gamification.infra.repository;

import com.inspark.sabeel.gamification.infra.entities.PointsEntity;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PointsRepository extends JpaRepository<PointsEntity, UUID> {
  Optional<PointsEntity> findByUserId(UUID userId);
}
