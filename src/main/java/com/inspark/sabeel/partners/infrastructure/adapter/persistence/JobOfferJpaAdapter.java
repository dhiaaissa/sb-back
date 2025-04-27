package com.inspark.sabeel.partners.infrastructure.adapter.persistence;

import com.inspark.sabeel.exception.NotFoundException;
import com.inspark.sabeel.partners.domain.model.JobOffer;
import com.inspark.sabeel.partners.domain.port.output.JobOffers;
import com.inspark.sabeel.partners.infrastructure.adapter.specification.JobOfferSpecification;
import com.inspark.sabeel.partners.infrastructure.entity.JobOfferEntity;
import com.inspark.sabeel.partners.infrastructure.mapper.JobOfferMapper;
import com.inspark.sabeel.partners.infrastructure.repository.JobOfferRepository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class JobOfferJpaAdapter implements JobOffers {
    private final JobOfferRepository jobOfferRepository;
    private final JobOfferMapper jobOfferMapper;

    @Override
    public JobOffer create(JobOffer jobOffer) {
        JobOfferEntity jobOfferEntity = jobOfferMapper.toEntity(jobOffer);
        JobOfferEntity savedEntity = jobOfferRepository.save(jobOfferEntity);
        return jobOfferMapper.toModel(savedEntity);
    }

    @Override
    public JobOffer update(JobOffer jobOffer) {
        JobOfferEntity oldJobOfferEntity = jobOfferRepository
                .findById(jobOffer.getId())
                .orElseThrow(() -> new NotFoundException(NotFoundException.NotFoundExceptionType.JOB_OFFER_NOT_FOUND));
        JobOfferEntity newJobOfferEntity = jobOfferMapper.toEntity(jobOffer);
        JobOfferEntity updatedJobOfferEntity =
                jobOfferRepository.save(jobOfferMapper.partialUpdate(newJobOfferEntity, oldJobOfferEntity));
        return jobOfferMapper.toModel(updatedJobOfferEntity);
    }

    @Override
    public Optional<JobOffer> findById(UUID id) {
        return jobOfferRepository.findById(id).map(jobOfferMapper::toModel);
    }

    @Override
    public List<JobOffer> findAll() {
        return this.jobOfferRepository.findAll().stream()
                .map(jobOfferMapper::toModel)
                .toList();
    }

    @Override
    public Page<JobOffer> findNearbyJobOffers(double latitude, double longitude, double distance, Pageable pageable) {
        return jobOfferRepository
                .findNearbyJobOffers(latitude, longitude, distance, pageable)
                .map(jobOfferMapper::toModel);
    }

    @Override
    public Page<JobOffer> findAllPaginated(String search, Pageable pageable, UUID partnerId) {
        Specification<JobOfferEntity> spec = JobOfferSpecification.search(search, partnerId);
        return jobOfferRepository.findAll(spec, pageable).map(jobOfferMapper::toModel);
    }

    @Override
    public void deleteById(UUID id) {
        jobOfferRepository.deleteById(id);
    }

	@Override
	public List<JobOffer> findFavoriteJobOffers() {
		return jobOfferRepository.findFavoriteJobOffers(true)
				.stream()
				.map(jobOfferMapper::toModel)
				.toList();
	}
}
