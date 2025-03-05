package com.inspark.sabeel.partners.domain.service;

import com.inspark.sabeel.exception.NotFoundException;
import com.inspark.sabeel.partners.domain.enums.OpportunityType;
import com.inspark.sabeel.partners.domain.model.JobOffer;
import com.inspark.sabeel.partners.domain.port.input.JobOfferUseCases;
import com.inspark.sabeel.partners.domain.port.output.JobOffers;
import com.inspark.sabeel.shared.annotation.DomainService;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@DomainService
@RequiredArgsConstructor
public class JobOfferService implements JobOfferUseCases {
    private final JobOffers joboffers;

    @Override
    public JobOffer create(JobOffer joboffer) {
        joboffer.setType(OpportunityType.JOB_OFFER);
        return this.joboffers.create(joboffer);
    }

    @Override
    public JobOffer update(JobOffer joboffer) {
        return this.joboffers.update(joboffer);
    }

    @Override
    public JobOffer findById(UUID id) {
        return this.joboffers
                .findById(id)
                .orElseThrow(() -> new NotFoundException(NotFoundException.NotFoundExceptionType.JOB_OFFER_NOT_FOUND));
    }

    @Override
    public List<JobOffer> findAll() {
        return this.joboffers.findAll();
    }

    @Override
    public Page<JobOffer> findAllPaginated(String search, Pageable pageable) {
        return this.joboffers.findAllPaginated(search, pageable);
    }

    @Override
    public void deleteById(UUID id) {
        this.joboffers.deleteById(id);
    }
}
