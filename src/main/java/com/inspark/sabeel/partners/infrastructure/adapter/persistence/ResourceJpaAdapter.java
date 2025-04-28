package com.inspark.sabeel.partners.infrastructure.adapter.persistence;

import static com.inspark.sabeel.partners.domain.enums.ResourceType.*;

import com.inspark.sabeel.exception.NotFoundException;
import com.inspark.sabeel.partners.domain.enums.PsychologicalSupportTag;
import com.inspark.sabeel.partners.domain.enums.ResourceType;
import com.inspark.sabeel.partners.domain.enums.resources.SocialSupportType;
import com.inspark.sabeel.partners.domain.model.*;
import com.inspark.sabeel.partners.domain.port.output.Resources;
import com.inspark.sabeel.partners.infrastructure.adapter.specification.ResourceSpecification;
import com.inspark.sabeel.partners.infrastructure.entity.FinancialSupportEntity;
import com.inspark.sabeel.partners.infrastructure.entity.PsychologicalSupportEntity;
import com.inspark.sabeel.partners.infrastructure.entity.SocialSupportEntity;
import com.inspark.sabeel.partners.infrastructure.mapper.ResourceMapper;
import com.inspark.sabeel.partners.infrastructure.repository.resources.FinancialSupportRepository;
import com.inspark.sabeel.partners.infrastructure.repository.resources.PsychologicalSupportRepository;
import com.inspark.sabeel.partners.infrastructure.repository.resources.SocialSupportRepository;
import com.inspark.sabeel.shared.annotation.DomainService;
import java.util.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.transaction.annotation.Transactional;

@DomainService
@RequiredArgsConstructor
@Transactional
public class ResourceJpaAdapter implements Resources {

    private final SocialSupportRepository socialSupportRepository;
    private final FinancialSupportRepository financialSupportRepository;
    private final PsychologicalSupportRepository psychologicalSupportRepository;
    private final ResourceMapper resourceMapper;

    @Override
    public Resource create(Resource resource) {
        switch (resource) {
            case SocialSupport socialSupport -> {
                SocialSupportEntity socialSupportEntity = resourceMapper.toSocialSupportEntity(socialSupport);
                SocialSupportEntity savedSocialSupportEntity = socialSupportRepository.save(socialSupportEntity);
                return resourceMapper.toSocialSupport(savedSocialSupportEntity);
            }
            case FinancialSupport financialSupport -> {
                FinancialSupportEntity financialSupportEntity =
                        resourceMapper.toFinancialSupportEntity(financialSupport);
                FinancialSupportEntity savedFinancialSupportEntity =
                        financialSupportRepository.save(financialSupportEntity);
                return resourceMapper.toFinancialSupport(savedFinancialSupportEntity);
            }
            case PsychologicalSupport psychologicalSupport -> {
                PsychologicalSupportEntity psychologicalSupportEntity =
                        resourceMapper.toPsychologicalSupportEntity(psychologicalSupport);
                PsychologicalSupportEntity savedPsychologicalSupportEntity =
                        psychologicalSupportRepository.save(psychologicalSupportEntity);
                return resourceMapper.toPsychologicalSupport(savedPsychologicalSupportEntity);
            }
            default -> throw new IllegalArgumentException("Unsupported resource type");
        }
    }

    @Override
    public Resource update(Resource resource) {
        switch (resource) {
            case SocialSupport socialSupport -> {
                SocialSupportEntity oldSocialSupportEntity = socialSupportRepository
                        .findById(socialSupport.getId())
                        .orElseThrow(() ->
                                new NotFoundException(NotFoundException.NotFoundExceptionType.RESOURCE_NOT_FOUND));
                SocialSupportEntity socialSupportEntity = resourceMapper.toSocialSupportEntity(socialSupport);
                SocialSupportEntity updatedSocialSupportEntity =
                        resourceMapper.partialSocialSupportUpdate(socialSupportEntity, oldSocialSupportEntity);
                SocialSupportEntity savedSocialSupportEntity = socialSupportRepository.save(updatedSocialSupportEntity);
                return resourceMapper.toSocialSupport(savedSocialSupportEntity);
            }
            case FinancialSupport financialSupport -> {
                FinancialSupportEntity oldFinancialSupportEntity = financialSupportRepository
                        .findById(financialSupport.getId())
                        .orElseThrow(() ->
                                new NotFoundException(NotFoundException.NotFoundExceptionType.RESOURCE_NOT_FOUND));
                FinancialSupportEntity financialSupportEntity =
                        resourceMapper.toFinancialSupportEntity(financialSupport);
                FinancialSupportEntity updatedFinancialSupportEntity =
                        resourceMapper.partialFinancialSupportUpdate(financialSupportEntity, oldFinancialSupportEntity);
                FinancialSupportEntity savedFinancialSupportEntity =
                        financialSupportRepository.save(updatedFinancialSupportEntity);
                return resourceMapper.toFinancialSupport(savedFinancialSupportEntity);
            }
            case PsychologicalSupport psychologicalSupport -> {
                PsychologicalSupportEntity oldPsychologicalSupportEntity = psychologicalSupportRepository
                        .findById(psychologicalSupport.getId())
                        .orElseThrow(() ->
                                new NotFoundException(NotFoundException.NotFoundExceptionType.RESOURCE_NOT_FOUND));
                PsychologicalSupportEntity psychologicalSupportEntity =
                        resourceMapper.toPsychologicalSupportEntity(psychologicalSupport);
                PsychologicalSupportEntity updatedPsychologicalSupportEntity =
                        resourceMapper.partialPsychologicalSupportUpdate(
                                psychologicalSupportEntity, oldPsychologicalSupportEntity);
                PsychologicalSupportEntity savedPsychologicalSupportEntity =
                        psychologicalSupportRepository.save(updatedPsychologicalSupportEntity);
                return resourceMapper.toPsychologicalSupport(savedPsychologicalSupportEntity);
            }
            default -> throw new IllegalStateException("Unexpected value: " + resource);
        }
    }

    @Override
    public void deleteById(UUID resourceId, ResourceType type) {
        switch (type) {
            case SOCIAL_SUPPORT -> socialSupportRepository.deleteById(resourceId);
            case FINANCIAL_SUPPORT -> financialSupportRepository.deleteById(resourceId);
            case PSYCHOLOGICAL_SUPPORT -> psychologicalSupportRepository.deleteById(resourceId);
            default -> throw new IllegalArgumentException("Unsupported resource type");
        }
    }

    @Override
    public void deleteAll() {
        socialSupportRepository.deleteAll();
        financialSupportRepository.deleteAll();
        psychologicalSupportRepository.deleteAll();
    }

    @Override
    public Optional<Resource> getById(UUID id, ResourceType type) {
        return switch (type) {
            case SOCIAL_SUPPORT -> socialSupportRepository.findById(id).map(resourceMapper::toSocialSupport);
            case FINANCIAL_SUPPORT -> financialSupportRepository.findById(id).map(resourceMapper::toFinancialSupport);
            case PSYCHOLOGICAL_SUPPORT -> psychologicalSupportRepository
                    .findById(id)
                    .map(resourceMapper::toPsychologicalSupport);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Resource> getAllByType(ResourceType type) {
        return switch (type) {
            case SOCIAL_SUPPORT -> new ArrayList<>(resourceMapper.toSocialSupports(socialSupportRepository.findAll()));
            case FINANCIAL_SUPPORT -> new ArrayList<>(
                    resourceMapper.toFinancialSupports(financialSupportRepository.findAll()));
            case PSYCHOLOGICAL_SUPPORT -> new ArrayList<>(
                    resourceMapper.toPsychologicalSupports(psychologicalSupportRepository.findAll()));
            default -> List.of();
        };
    }

    @Override
    public Map<ResourceType, List<Resource>> getAllByTypeGrouped() {
        Map<ResourceType, List<Resource>> groupedResources = new HashMap<>();

        List<Resource> socialSupports =
                new ArrayList<>(resourceMapper.toSocialSupports(socialSupportRepository.findAll()));
        List<Resource> financialSupports =
                new ArrayList<>(resourceMapper.toFinancialSupports(financialSupportRepository.findAll()));
        List<Resource> psychologicalSupports =
                new ArrayList<>(resourceMapper.toPsychologicalSupports(psychologicalSupportRepository.findAll()));

        groupedResources.put(SOCIAL_SUPPORT, socialSupports);
        groupedResources.put(FINANCIAL_SUPPORT, financialSupports);
        groupedResources.put(PSYCHOLOGICAL_SUPPORT, psychologicalSupports);

        return groupedResources;
    }

    @Override
    public Page<SocialSupport> findAllSocialSupportPaginated(String search, Pageable pageable, SocialSupportType type) {
        Specification<SocialSupportEntity> spec = ResourceSpecification.searchSocialSupport(search, type);
        return socialSupportRepository.findAll(spec, pageable).map(resourceMapper::toSocialSupport);
    }

    @Override
    public Page<FinancialSupport> findAllFinancialSupportPaginated(String search, Pageable pageable) {
        Specification<FinancialSupportEntity> spec = ResourceSpecification.searchFinancialSupport(search);
        return financialSupportRepository.findAll(spec, pageable).map(resourceMapper::toFinancialSupport);
    }

    @Override
    public Page<PsychologicalSupport> findAllPsychologicalSupportPaginated(String search, Pageable pageable) {
        Specification<PsychologicalSupportEntity> spec = ResourceSpecification.searchPsychologicalSupport(search);
        return psychologicalSupportRepository.findAll(spec, pageable).map(resourceMapper::toPsychologicalSupport);
    }

    @Override
    public Map<ResourceType, List<Resource>> getAllByPartnerId(UUID partnerId) {
        Map<ResourceType, List<Resource>> groupedResources = new HashMap<>();

        List<Resource> socialSupports =
                new ArrayList<>(resourceMapper.toSocialSupports(socialSupportRepository.findAllByPartnerId(partnerId)));
        List<Resource> financialSupports = new ArrayList<>(
                resourceMapper.toFinancialSupports(financialSupportRepository.findAllByPartnerId(partnerId)));
        List<Resource> psychologicalSupports = new ArrayList<>(
                resourceMapper.toPsychologicalSupports(psychologicalSupportRepository.findAllByPartnerId(partnerId)));

        groupedResources.put(SOCIAL_SUPPORT, socialSupports);
        groupedResources.put(FINANCIAL_SUPPORT, financialSupports);
        groupedResources.put(PSYCHOLOGICAL_SUPPORT, psychologicalSupports);

        return groupedResources;
    }

    @Override
    public Page<PsychologicalSupport> findNearByPsychologicalSupport(
            Double latitude, Double longitude, Pageable pageable, Double radius) {
        Page<PsychologicalSupportEntity> psychologicalSupportPage =
                psychologicalSupportRepository.findNearbyPsychologicalSupport(latitude, longitude, radius, pageable);
        return psychologicalSupportPage.map(resourceMapper::toPsychologicalSupport);
    }

    @Override
    public Page<SocialSupport> findNearBySocialSupport(
            Double latitude, Double longitude, Pageable pageable, Double radius, SocialSupportType type) {
        Page<SocialSupportEntity> socialSupportPage =
                socialSupportRepository.findNearbySocialSupport(latitude, longitude, radius, type, pageable);
        return socialSupportPage.map(resourceMapper::toSocialSupport);
    }

    @Override
    public Page<PsychologicalSupport> findPsychologicalSupportByTags(
            Set<PsychologicalSupportTag> tags, Pageable pageable) {
        Specification<PsychologicalSupportEntity> spec = ResourceSpecification.filterByTags(tags);
        return psychologicalSupportRepository.findAll(spec, pageable).map(resourceMapper::toPsychologicalSupport);
    }

    //  @Override
    //  public Page<Resource> findNearByResources(
    //      Double latitude, Double longitude, Pageable pageable, Double radius) {
    //
    //    Page<SocialSupportEntity> socialSupportPage =
    //        socialSupportRepository.findNearbySocialSupport(latitude, longitude, radius, pageable);
    //    Page<PsychologicalSupportEntity> psychologicalSupportPage =
    //        psychologicalSupportRepository.findNearbyPsychologicalSupport(
    //            latitude, longitude, radius, pageable);
    //
    //    List<Resource> resources = new ArrayList<>();
    //    List<SocialSupport> socialSupports =
    //        socialSupportPage.getContent().stream().map(resourceMapper::toSocialSupport).toList();
    //    List<PsychologicalSupport> psychologicalSupports =
    //        psychologicalSupportPage.getContent().stream()
    //            .map(resourceMapper::toPsychologicalSupport)
    //            .toList();
    //    resources.addAll(socialSupports);
    //    resources.addAll(psychologicalSupports);
    //
    //    return new PageImpl<>(resources, pageable, socialSupportPage.getTotalElements());
    //  }

	@Override
	public List<FinancialSupport> findFavoriteFinancialSupport() {
		return financialSupportRepository.findFavoriteFinancialSupport(true)
				.stream()
				.map(resourceMapper::toFinancialSupport)
				.toList();
	}

	@Override
	public List<SocialSupport> findFavoriteSocialSupport() {
		return socialSupportRepository.findFavoriteSocialSupport(true)
				.stream()
				.map(resourceMapper::toSocialSupport)
				.toList();
	}
	@Override
	public List<PsychologicalSupport> findFavoritePsychologicalSupport() {
		return psychologicalSupportRepository.findFavoritePsychologicalSupport(true)
				.stream()
				.map(resourceMapper::toPsychologicalSupport)
				.toList();
	}

	public FinancialSupport updateIsFavoriteFinancialSupport(UUID id, Boolean isFavorite) {
		FinancialSupportEntity financialSupportEntity = financialSupportRepository
			.findById(id)
			.orElseThrow(() ->
				new NotFoundException(NotFoundException.NotFoundExceptionType.RESOURCE_NOT_FOUND));
		financialSupportEntity.setIsFavorite(isFavorite);
		FinancialSupportEntity updatedFinancialSupportEntity =
			financialSupportRepository.save(financialSupportEntity);
		return resourceMapper.toFinancialSupport(updatedFinancialSupportEntity);
	}
	public SocialSupport updateIsFavoriteSocialSupport(UUID id, Boolean isFavorite) {
		SocialSupportEntity socialSupportEntity = socialSupportRepository
			.findById(id)
			.orElseThrow(() ->
				new NotFoundException(NotFoundException.NotFoundExceptionType.RESOURCE_NOT_FOUND));
		socialSupportEntity.setIsFavorite(isFavorite);
		SocialSupportEntity updatedSocialSupportEntity =
			socialSupportRepository.save(socialSupportEntity);
		return resourceMapper.toSocialSupport(updatedSocialSupportEntity);
	}
	public PsychologicalSupport updateIsFavoritePsychologicalSupport(UUID id, Boolean isFavorite) {
		PsychologicalSupportEntity psychologicalSupportEntity = psychologicalSupportRepository
			.findById(id)
			.orElseThrow(() ->
				new NotFoundException(NotFoundException.NotFoundExceptionType.RESOURCE_NOT_FOUND));
		psychologicalSupportEntity.setIsFavorite(isFavorite);
		PsychologicalSupportEntity updatedPsychologicalSupportEntity =
			psychologicalSupportRepository.save(psychologicalSupportEntity);
		return resourceMapper.toPsychologicalSupport(updatedPsychologicalSupportEntity);
	}

}
