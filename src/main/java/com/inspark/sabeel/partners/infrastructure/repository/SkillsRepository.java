package com.inspark.sabeel.partners.infrastructure.repository;

import com.inspark.sabeel.partners.infrastructure.entity.SkillEntity;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface SkillsRepository
    extends JpaRepository<SkillEntity, UUID>, JpaSpecificationExecutor<SkillEntity> {}
