package com.inspark.sabeel.partners.domain.service;

import com.inspark.sabeel.exception.NotFoundException;
import com.inspark.sabeel.partners.domain.enums.PsychologicalSupportTag;
import com.inspark.sabeel.partners.domain.enums.ResourceType;
import com.inspark.sabeel.partners.domain.enums.resources.SocialSupportType;
import com.inspark.sabeel.partners.domain.model.*;
import com.inspark.sabeel.partners.domain.port.input.ResourceUseCases;
import com.inspark.sabeel.partners.domain.port.output.Partners;
import com.inspark.sabeel.partners.domain.port.output.Resources;
import com.inspark.sabeel.shared.annotation.DomainService;
import com.inspark.sabeel.survey.domain.model.PsychologicalState;
import com.inspark.sabeel.survey.domain.model.Survey;
import com.inspark.sabeel.survey.domain.port.input.SurveyUseCases;
import com.inspark.sabeel.users.domain.model.User;
import com.inspark.sabeel.users.domain.port.output.Users;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@DomainService
@RequiredArgsConstructor
public class ResourceService implements ResourceUseCases {

    private final Resources resources;
    private final Partners partners;
    private final Users users;
    private final SurveyUseCases surveyUseCases;

    @Override
    public Resource create(Resource resource, UUID partnerId) {
        Partner partner = partners.findById(partnerId)
                .orElseThrow(() -> new NotFoundException(NotFoundException.NotFoundExceptionType.PARTNER_NOT_FOUND));
        resource.setPartner(partner);
        return resources.create(resource);
    }

    @Override
    public Resource update(Resource resource, UUID partnerId) {
        return resources.update(resource);
    }

    @Override
    public void deleteById(UUID resourceId, ResourceType type) {
        getById(resourceId, type);
        resources.deleteById(resourceId, type);
    }

    @Override
    public void deleteAll() {
        resources.deleteAll();
    }

    @Override
    public Resource getById(UUID id, ResourceType type) {
        return resources
                .getById(id, type)
                .orElseThrow(() -> new NotFoundException(NotFoundException.NotFoundExceptionType.RESOURCE_NOT_FOUND));
    }

    @Override
    public List<Resource> getAllByType(ResourceType type) {
        return resources.getAllByType(type);
    }

    @Override
    public Map<ResourceType, List<Resource>> getAllByTypeGrouped() {
        return resources.getAllByTypeGrouped();
    }

    @Override
    public Page<SocialSupport> findAllSocialSupportPaginated(String search, Pageable pageable, SocialSupportType type) {
        return resources.findAllSocialSupportPaginated(search, pageable, type);
    }

    @Override
    public Page<FinancialSupport> findAllFinancialSupportPaginated(String search, Pageable pageable) {
        return resources.findAllFinancialSupportPaginated(search, pageable);
    }

    @Override
    public Page<PsychologicalSupport> findAllPsychologicalSupportPaginated(String search, Pageable pageable) {
        return resources.findAllPsychologicalSupportPaginated(search, pageable);
    }

    @Override
    public Map<ResourceType, List<Resource>> getAllByPartnerId(UUID partnerId) {
        partners.findById(partnerId);
        return resources.getAllByPartnerId(partnerId);
    }

    @Override
    public Page<PsychologicalSupport> findNearbyPsychologicalSupport(
            UUID userId,
            Pageable pageable,
            Double currentLatitude,
            Double currentLongitude,
            Boolean matchWithCurrentLocation,
            int radius) {
        User user = users.findById(userId)
                .orElseThrow(() -> new NotFoundException(NotFoundException.NotFoundExceptionType.USER_NOT_FOUND));

        if (matchWithCurrentLocation) {
            return resources.findNearByPsychologicalSupport(
                    currentLatitude, currentLongitude, pageable, (double) (radius * 1000));

        } else {
            return resources.findNearByPsychologicalSupport(
                    user.getLocation().getLatitude(), user.getLocation().getLongitude(), pageable, (double)
                            (radius * 1000));
        }
    }

    @Override
    public Page<SocialSupport> findNearbySocialSupport(
            UUID userId,
            Pageable pageable,
            Double currentLatitude,
            Double currentLongitude,
            Boolean matchWithCurrentLocation,
            int radius,
            SocialSupportType type) {

        User user = users.findById(userId)
                .orElseThrow(() -> new NotFoundException(NotFoundException.NotFoundExceptionType.USER_NOT_FOUND));

        if (matchWithCurrentLocation) {
            return resources.findNearBySocialSupport(
                    currentLatitude, currentLongitude, pageable, (double) (radius * 1000), type);
        } else {
            return resources.findNearBySocialSupport(
                    user.getLocation().getLatitude(),
                    user.getLocation().getLongitude(),
                    pageable,
                    (double) (radius * 1000),
                    type);
        }
    }

    @Override
    public Page<PsychologicalSupport> getRecommendedPsychologicalSupport(UUID userId, Pageable pageable) {
        Survey latestPsychologicalSurvey = this.surveyUseCases.findLatestPsychologicalSurveyAnsweredByUser(userId);

        if (latestPsychologicalSurvey == null) {
            return resources.findAllPsychologicalSupportPaginated("", pageable);
        }

        PsychologicalState userState = surveyUseCases.calculateState(userId, latestPsychologicalSurvey.getId());

        Set<PsychologicalSupportTag> tags = PsychologicalSupportTag.getTagsForLevel(userState.getStressLevel());

        // Fetch resources based on the user's state
        return resources.findPsychologicalSupportByTags(tags, pageable);
    }

	@Override
	public List<FinancialSupport> findFavoriteFinancialSupport(){
		return resources.findFavoriteFinancialSupport();
	}

	@Override
	public List<SocialSupport> findFavoriteSocialSupport() {
		return resources.findFavoriteSocialSupport();
	}

	@Override
	public List<PsychologicalSupport> findFavoritePsychologicalSupport() {
		return resources.findFavoritePsychologicalSupport();
	}

	@Override
	public FinancialSupport updateIsFavoriteFinancialSupport(UUID id, Boolean isFavorite) {
		return resources.updateIsFavoriteFinancialSupport(id, isFavorite);
	}
	@Override
	public SocialSupport updateIsFavoriteSocialSupport(UUID id, Boolean isFavorite) {
		return resources.updateIsFavoriteSocialSupport(id, isFavorite);
	}
	@Override
	public PsychologicalSupport updateIsFavoritePsychologicalSupport(UUID id, Boolean isFavorite) {
		return resources.updateIsFavoritePsychologicalSupport(id, isFavorite);
	}
}
