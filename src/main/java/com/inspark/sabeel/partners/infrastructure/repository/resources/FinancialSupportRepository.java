package com.inspark.sabeel.partners.infrastructure.repository.resources;

import com.inspark.sabeel.partners.infrastructure.entity.FinancialSupportEntity;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface FinancialSupportRepository
    extends JpaRepository<FinancialSupportEntity, UUID>,
        JpaSpecificationExecutor<FinancialSupportEntity> {

  List<FinancialSupportEntity> findAllByPartnerId(UUID partnerId);

  Long countByPartnerId(UUID id);

  List<FinancialSupportEntity> findAllByIdIn(List<UUID> ids);
}
