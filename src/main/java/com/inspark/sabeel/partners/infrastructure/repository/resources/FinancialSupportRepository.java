package com.inspark.sabeel.partners.infrastructure.repository.resources;

import com.inspark.sabeel.partners.infrastructure.entity.FinancialSupportEntity;
import java.util.List;
import java.util.UUID;

import com.inspark.sabeel.partners.infrastructure.entity.JobOfferEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface FinancialSupportRepository
        extends JpaRepository<FinancialSupportEntity, UUID>, JpaSpecificationExecutor<FinancialSupportEntity> {

    List<FinancialSupportEntity> findAllByPartnerId(UUID partnerId);

    Long countByPartnerId(UUID id);

	@Query("SELECT o FROM FinancialSupportEntity o WHERE o.isFavorite = :isFavorite")
	List<FinancialSupportEntity> findFavoriteFinancialSupport(@Param("isFavorite") boolean isFavorite);

}
