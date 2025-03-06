package com.inspark.sabeel.profilling.infrastructure.repository;

import com.inspark.sabeel.profilling.infrastructure.entity.WorkExperienceEntity;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WorkExperienceRepository extends JpaRepository<WorkExperienceEntity, UUID> {
    Optional<WorkExperienceEntity> findByUserId(UUID userId);
}
