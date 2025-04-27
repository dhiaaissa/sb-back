package com.inspark.sabeel.partners.domain.port.input;

import com.inspark.sabeel.partners.domain.model.Opportunity;
import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface OpportunityUseCases {

    List<Opportunity> findAll();

    Page<Opportunity> findAllPaginated(String search, Pageable pageable);

}
