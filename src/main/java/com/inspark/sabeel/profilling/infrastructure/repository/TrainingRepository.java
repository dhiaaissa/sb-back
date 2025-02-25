package com.inspark.sabeel.profilling.infrastructure.repository;

import com.inspark.sabeel.profilling.infrastructure.entity.TrainingEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface TrainingRepository extends JpaRepository<TrainingEntity, UUID> {
    List<TrainingEntity> findByUserId(UUID userId);
}