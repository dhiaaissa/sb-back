package com.inspark.sabeel.profilling.infrastructure.repository;

import com.inspark.sabeel.profilling.infrastructure.entity.EducationEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.ListCrudRepository;

import java.util.UUID;

public interface EducationRepository extends JpaRepository<EducationEntity, UUID>, ListCrudRepository<EducationEntity, UUID> {
}
