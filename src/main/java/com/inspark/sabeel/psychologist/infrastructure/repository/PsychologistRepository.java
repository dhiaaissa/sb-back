package com.inspark.sabeel.psychologist.infrastructure.repository;

import com.inspark.sabeel.psychologist.infrastructure.entity.PsychologistEntity;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface PsychologistRepository
        extends JpaRepository<PsychologistEntity, UUID>, JpaSpecificationExecutor<PsychologistEntity> {}
