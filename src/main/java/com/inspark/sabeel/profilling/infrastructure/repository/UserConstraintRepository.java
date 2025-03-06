package com.inspark.sabeel.profilling.infrastructure.repository;

import com.inspark.sabeel.profilling.infrastructure.entity.UserConstraintEntity;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserConstraintRepository extends JpaRepository<UserConstraintEntity, UUID> {
    Optional<UserConstraintEntity> findByUserId(UUID userId);
}
