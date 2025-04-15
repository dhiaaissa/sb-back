package com.inspark.sabeel.partners.infrastructure.repository;

import com.inspark.sabeel.partners.infrastructure.entity.PartnerEntity;
import com.inspark.sabeel.partners.infrastructure.entity.projection.IPartnerProjection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;

public interface PartnerRepository
    extends JpaRepository<PartnerEntity, UUID>, JpaSpecificationExecutor<PartnerEntity> {
  Optional<PartnerEntity> findByName(String name);

  //    PartnerEntity findByContactEmail(String contactEmail);

  List<PartnerEntity> findByContactEmail(String contactEmail);

  List<IPartnerProjection> findAllProjectedBy();

  @Query("SELECT p.type, COUNT(p) FROM PartnerEntity p GROUP BY p.type")
  List<Object[]> countByType();

  @Query("SELECT p.name, COUNT(o) FROM OpportunityEntity o JOIN o.partner p GROUP BY p.name")
  List<Object[]> countOpportunitiesByPartner();

  //    @Query("SELECT p.name, COUNT(m) FROM UserOpportunityMatch m JOIN m.opportunity o JOIN
  // o.partner p GROUP BY p.name")
  //    List<Object[]> countMatchesByPartner();
}
