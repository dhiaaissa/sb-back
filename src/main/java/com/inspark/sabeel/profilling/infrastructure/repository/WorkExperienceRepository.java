package com.inspark.sabeel.profilling.infrastructure.repository;

import com.inspark.sabeel.profilling.infrastructure.entity.WorkExperienceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface WorkExperienceRepository extends JpaRepository<WorkExperienceEntity, UUID> {
    List<WorkExperienceEntity> findByUserId(UUID userId);
}