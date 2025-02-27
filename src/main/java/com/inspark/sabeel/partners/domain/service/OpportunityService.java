package com.inspark.sabeel.partners.domain.service;

import com.inspark.sabeel.exception.NotFoundException;
import com.inspark.sabeel.partners.domain.model.JobOffer;
import com.inspark.sabeel.partners.domain.model.Opportunity;
import com.inspark.sabeel.partners.domain.model.Training;
import com.inspark.sabeel.partners.domain.port.input.OpportunityUseCases;
import com.inspark.sabeel.partners.domain.port.output.Opportunities;
import com.inspark.sabeel.shared.annotation.DomainService;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@DomainService
@RequiredArgsConstructor
public class OpportunityService implements OpportunityUseCases {

  private final Opportunities opportunities;

  @Override
  public List<Opportunity> findAll() {
    return this.opportunities.findAll();
  }

  @Override
  public Page<Opportunity> findAllPaginated(String search, Pageable pageable) {
    return this.opportunities.findAllPaginated(search, pageable);
  }
}
