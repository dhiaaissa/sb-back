package com.inspark.sabeel.partners.infrastructure.adapter.persistence;

import com.inspark.sabeel.exception.NotFoundException;
import com.inspark.sabeel.partners.domain.enums.OpportunityType;
import com.inspark.sabeel.partners.domain.model.Opportunity;
import com.inspark.sabeel.partners.domain.port.output.Opportunities;
import com.inspark.sabeel.partners.infrastructure.adapter.specification.OpportunitySpecification;
import com.inspark.sabeel.partners.infrastructure.entity.OpportunityEntity;
import com.inspark.sabeel.partners.infrastructure.mapper.OpportunityMapper;
import com.inspark.sabeel.partners.infrastructure.repository.OpportunityRepository;
import java.util.List;
import java.util.UUID;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OpportunityJpaAdapter implements Opportunities {
    private final OpportunityRepository opportunityRepository;
    private final OpportunityMapper opportunityMapper;

    @Override
    public List<Opportunity> findAll() {
        return this.opportunityRepository.findAll().stream()
                .map(opportunityMapper::toModel)
                .toList();
    }

    @Override
    public Page<Opportunity> findAllPaginated(String search, Pageable pageable) {
        Specification<OpportunityEntity> spec = OpportunitySpecification.search(search);
        return opportunityRepository.findAll(spec, pageable).map(opportunityMapper::toModel);
    }




}
