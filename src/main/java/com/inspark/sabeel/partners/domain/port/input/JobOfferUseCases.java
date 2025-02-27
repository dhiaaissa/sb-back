package com.inspark.sabeel.partners.domain.port.input;

import com.inspark.sabeel.partners.domain.model.JobOffer;
import java.util.List;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface JobOfferUseCases {
  JobOffer create(JobOffer jobOffer);

  JobOffer update(JobOffer jobOffer);

  JobOffer findById(UUID id);

  List<JobOffer> findAll();

  Page<JobOffer> findAllPaginated(String search, Pageable pageable);

  void deleteById(UUID id);
}
