package com.inspark.sabeel.partners.infrastructure.repository;

import com.inspark.sabeel.partners.domain.enums.OpportunityType;
import com.inspark.sabeel.partners.infrastructure.entity.OpportunityEntity;

import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface OpportunityRepository
        extends JpaRepository<OpportunityEntity, UUID>, JpaSpecificationExecutor<OpportunityEntity> {


}
