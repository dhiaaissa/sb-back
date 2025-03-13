package com.inspark.sabeel.partners.infrastructure.adapter.persistence;

import com.inspark.sabeel.partners.domain.model.Partner;
import com.inspark.sabeel.partners.domain.model.PartnerProjection;
import com.inspark.sabeel.partners.domain.port.output.Partners;
import com.inspark.sabeel.partners.infrastructure.adapter.specification.PartnerSpecification;
import com.inspark.sabeel.partners.infrastructure.entity.PartnerEntity;
import com.inspark.sabeel.partners.infrastructure.entity.projection.IPartnerProjection;
import com.inspark.sabeel.partners.infrastructure.mapper.PartnerMapper;
import com.inspark.sabeel.partners.infrastructure.repository.PartnerRepository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;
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

    @Override
    public Partner save(Partner partner) {
        PartnerEntity partnerEntity = partnerMapper.toEntity(partner);
        PartnerEntity savedPartnerEntity = partnerRepository.save(partnerEntity);
        return partnerMapper.toModel(savedPartnerEntity);
    }

    @Override
    public List<Partner> saveAll(List<Partner> partners) {
        List<PartnerEntity> partnerEntities = partnerMapper.toEntities(partners);
        List<PartnerEntity> savedPartnerEntities = partnerRepository.saveAll(partnerEntities);
        return partnerMapper.toModels(savedPartnerEntities);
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
        return partnerMapper.toModels(partnerRepository.findAll());
    }

    @Override
    public List<PartnerProjection> findAllProjectedBy() {
        List<IPartnerProjection> projections = partnerRepository.findAllProjectedBy();
        return projections.stream().map(partnerMapper::toProjection).collect(Collectors.toList());
    }

    @Override
    public Page<Partner> findAllPaginated(String search, Pageable pageable) {
        Specification<PartnerEntity> spec = PartnerSpecification.search(search);
        return partnerRepository.findAll(spec, pageable).map(partnerMapper::toModel);
    }
}
