package com.inspark.sabeel.partners.infrastructure.adapter.persistence;

import com.inspark.sabeel.partners.domain.model.Partner;
import com.inspark.sabeel.partners.domain.model.PartnerProjection;
import com.inspark.sabeel.partners.domain.port.output.Partners;
import com.inspark.sabeel.partners.infrastructure.adapter.specification.PartnerSpecification;
import com.inspark.sabeel.partners.infrastructure.entity.PartnerEntity;
import com.inspark.sabeel.partners.infrastructure.entity.projection.IPartnerProjection;
import com.inspark.sabeel.partners.infrastructure.mapper.PartnerMapper;
import com.inspark.sabeel.partners.infrastructure.repository.JobOfferRepository;
import com.inspark.sabeel.partners.infrastructure.repository.PartnerRepository;
import com.inspark.sabeel.partners.infrastructure.repository.TrainingRepository;
import com.inspark.sabeel.partners.infrastructure.repository.resources.FinancialSupportRepository;
import com.inspark.sabeel.partners.infrastructure.repository.resources.PsychologicalSupportRepository;
import com.inspark.sabeel.partners.infrastructure.repository.resources.SocialSupportRepository;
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
public class PartnerJpaAdapter implements Partners {

    private final PartnerRepository partnerRepository;
    private final PartnerMapper partnerMapper;
    private final TrainingRepository trainingRepository;
    private final JobOfferRepository jobOfferRepository;
    private final PsychologicalSupportRepository psychologicalSupportRepository;
    private final SocialSupportRepository socialSupportRepository;
    private final FinancialSupportRepository financialSupportRepository;

    @Override
    public Partner save(Partner partner) {
        PartnerEntity partnerEntity = partnerMapper.toEntity(partner);
        PartnerEntity savedPartnerEntity = partnerRepository.save(partnerEntity);
        return partnerMapper.toModel(savedPartnerEntity);
    }

    @Override
    public Partner update(Partner partner, UUID id) {
        PartnerEntity oldPartner = partnerRepository.findById(id).orElse(null);
        if (oldPartner == null) {
            return save(partner);
        }
        PartnerEntity newPartner = partnerMapper.toEntity(partner);
        PartnerEntity updatedPartner = partnerMapper.partialUpdate(newPartner, oldPartner);
        if (partner.getLogo() == null) {
            updatedPartner.setLogo(null);
        }
        return partnerMapper.toModel(partnerRepository.save(updatedPartner));
    }

    @Override
    public void deleteById(UUID id) {
        partnerRepository.deleteById(id);
    }

    @Override
    public Optional<Partner> findById(UUID id) {
        return partnerRepository.findById(id).map(partnerMapper::toModel);
    }

    @Override
    public List<Partner> findAll() {
        List<PartnerEntity> partners = partnerRepository.findAll();
        List<Partner> mappedPartners =
                partners.stream().map(partnerMapper::toModel).toList();

        for (Partner partner : mappedPartners) {

            var totalPsychologicalSupport = psychologicalSupportRepository.countByPartnerId(partner.getId());
            var totalSocialSupport = socialSupportRepository.countByPartnerId(partner.getId());
            var totalFinancialSupport = financialSupportRepository.countByPartnerId(partner.getId());
            partner.setOpportunitiesCount((long)
                    (partner.getJobOffers().size() + partner.getTrainings().size()));
            partner.setRessourcesCount(totalPsychologicalSupport + totalSocialSupport + totalFinancialSupport);
        }
        return mappedPartners;
    }

    @Override
    public List<PartnerProjection> findAllProjectedBy() {
        List<IPartnerProjection> projections = partnerRepository.findAllProjectedBy();
        return projections.stream().map(partnerMapper::toProjection).toList();
    }

    @Override
    public Page<Partner> findAllPaginated(String search, Pageable pageable) {
        Specification<PartnerEntity> spec = PartnerSpecification.search(search);
        return partnerRepository.findAll(spec, pageable).map(partnerMapper::toModel);
    }

    @Override
    public Page<Partner> findAllPaginatedbyCity(String city, Pageable pageable) {
        Specification<PartnerEntity> spec = PartnerSpecification.searchByCity(city);
        return partnerRepository.findAll(spec, pageable).map(partnerMapper::toModel);
    }


}
