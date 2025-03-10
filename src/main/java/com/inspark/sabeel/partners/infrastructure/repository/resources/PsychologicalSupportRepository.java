package com.inspark.sabeel.partners.infrastructure.repository.resources;

import com.inspark.sabeel.partners.infrastructure.entity.PsychologicalSupportEntity;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface PsychologicalSupportRepository
    extends JpaRepository<PsychologicalSupportEntity, UUID>,
        JpaSpecificationExecutor<PsychologicalSupportEntity> {
  List<PsychologicalSupportEntity> findAllByPartnerId(UUID partnerId);
}
