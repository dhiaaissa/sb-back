package com.inspark.sabeel.profilling.infrastructure.repository;

import com.inspark.sabeel.profilling.infrastructure.entity.TrainingEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.ListCrudRepository;

import java.util.UUID;

public interface TrainingRepository extends JpaRepository<TrainingEntity, UUID>, ListCrudRepository<TrainingEntity, UUID> {
}