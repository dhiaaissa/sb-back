package com.inspark.sabeel.profilling.infrastructure.repository;

import com.inspark.sabeel.profilling.infrastructure.entity.UserConstraintEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface UserConstraintRepository extends JpaRepository<UserConstraintEntity, UUID> {
    Optional<UserConstraintEntity> findByUserId(UUID userId);
}
