package com.inspark.sabeel.matching.infrastructure.adapter.persistence;

import com.inspark.sabeel.matching.domain.model.MatchedJobOffer;
import com.inspark.sabeel.matching.domain.port.output.MatchedJobOffers;
import com.inspark.sabeel.matching.infrastructure.entity.MatchedJobOfferEntity;
import com.inspark.sabeel.matching.infrastructure.mapper.MatchingMapper;
import com.inspark.sabeel.matching.infrastructure.repository.MatchedJobOfferRepository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class MatchedJobOfferJpaAdapter implements MatchedJobOffers {

    private final MatchedJobOfferRepository matchedJobOfferRepository;
    private final MatchingMapper matchingMapper;

    @Override
    public MatchedJobOffer create(MatchedJobOffer jobOffer) {
        MatchedJobOfferEntity jobOfferEntity = matchingMapper.toEntity(jobOffer);
        MatchedJobOfferEntity savedEntity = matchedJobOfferRepository.save(jobOfferEntity);
        return matchingMapper.toModel(savedEntity);
    }

    @Override
    public List<MatchedJobOffer> createBatch(List<MatchedJobOffer> jobOffers) {
        List<MatchedJobOfferEntity> jobOfferEntities =
                jobOffers.stream().map(matchingMapper::toEntity).toList();
        List<MatchedJobOfferEntity> savedEntities = matchedJobOfferRepository.saveAll(jobOfferEntities);
        return savedEntities.stream().map(matchingMapper::toModel).toList();
    }

    @Override
    public Optional<MatchedJobOffer> findById(UUID id) {
        return matchedJobOfferRepository.findById(id).map(matchingMapper::toModel);
    }

    @Override
    public void deleteById(UUID id) {
        matchedJobOfferRepository.deleteById(id);
    }

    @Override
    public List<MatchedJobOffer> findAll() {
        return this.matchedJobOfferRepository.findAll().stream()
                .map(matchingMapper::toModel)
                .toList();
    }

    @Override
    public List<MatchedJobOffer> findByUserId(UUID userId) {
        return this.matchedJobOfferRepository.findByUserId(userId).stream()
                .map(matchingMapper::toModel)
                .toList();
    }

    @Override
    public void deleteAllByIdInBatch(List<UUID> matchesToDelete) {
        matchedJobOfferRepository.deleteAllByIdInBatch(matchesToDelete);
    }
}
