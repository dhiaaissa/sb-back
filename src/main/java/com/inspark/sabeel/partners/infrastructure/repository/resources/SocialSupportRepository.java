package com.inspark.sabeel.partners.infrastructure.repository.resources;

import com.inspark.sabeel.partners.infrastructure.entity.SocialSupportEntity;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface SocialSupportRepository
    extends JpaRepository<SocialSupportEntity, UUID>,
        JpaSpecificationExecutor<SocialSupportEntity> {
  List<SocialSupportEntity> findAllByPartnerId(UUID partnerId);
}
