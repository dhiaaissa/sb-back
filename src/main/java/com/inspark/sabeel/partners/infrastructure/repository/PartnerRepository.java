package com.inspark.sabeel.partners.infrastructure.repository;

import com.inspark.sabeel.partners.infrastructure.entity.PartnerEntity;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface PartnerRepository
    extends JpaRepository<PartnerEntity, UUID>, JpaSpecificationExecutor<PartnerEntity> {}
