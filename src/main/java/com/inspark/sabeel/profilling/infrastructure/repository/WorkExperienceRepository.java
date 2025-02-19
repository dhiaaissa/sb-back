package com.inspark.sabeel.profilling.infrastructure.repository;

import com.inspark.sabeel.profilling.infrastructure.entity.WorkExperienceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.ListCrudRepository;

import java.util.UUID;

public interface WorkExperienceRepository extends JpaRepository<WorkExperienceEntity, UUID>, ListCrudRepository<WorkExperienceEntity, UUID> {
}