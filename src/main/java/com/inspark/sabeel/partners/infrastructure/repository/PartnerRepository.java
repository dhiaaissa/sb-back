package com.inspark.sabeel.partners.infrastructure.repository;

import com.inspark.sabeel.partners.infrastructure.entity.PartnerEntity;
import com.inspark.sabeel.partners.infrastructure.entity.projection.IPartnerProjection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface PartnerRepository extends JpaRepository<PartnerEntity, UUID>, JpaSpecificationExecutor<PartnerEntity> {
    Optional<PartnerEntity> findByName(String name);

    PartnerEntity findByContactEmail(String contactEmail);

    List<IPartnerProjection> findAllProjectedBy();
}
