package com.inspark.sabeel.profilling.infrastructure.repository;

import com.inspark.sabeel.profilling.infrastructure.entity.UserTrainingEntity;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserTrainingRepository extends JpaRepository<UserTrainingEntity, UUID> {
    Optional<UserTrainingEntity> findByUserId(UUID userId);
}
