package com.inspark.sabeel.partners.domain.port.output;

import com.inspark.sabeel.partners.domain.enums.PsychologicalSupportTag;
import com.inspark.sabeel.partners.domain.enums.ResourceType;
import com.inspark.sabeel.partners.domain.enums.resources.SocialSupportType;
import com.inspark.sabeel.partners.domain.model.FinancialSupport;
import com.inspark.sabeel.partners.domain.model.PsychologicalSupport;
import com.inspark.sabeel.partners.domain.model.Resource;
import com.inspark.sabeel.partners.domain.model.SocialSupport;
import java.util.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface Resources {
    Resource create(Resource resource);

    Resource update(Resource resource);

    void deleteById(UUID resourceId, ResourceType type);

    void deleteAll();

    Optional<Resource> getById(UUID id, ResourceType type);

    List<Resource> getAllByType(ResourceType type);

    Map<ResourceType, List<Resource>> getAllByTypeGrouped();

    Page<SocialSupport> findAllSocialSupportPaginated(String search, Pageable pageable, SocialSupportType type);

    Page<FinancialSupport> findAllFinancialSupportPaginated(String search, Pageable pageable);

    Page<PsychologicalSupport> findAllPsychologicalSupportPaginated(String search, Pageable pageable);

    Map<ResourceType, List<Resource>> getAllByPartnerId(UUID partnerId);

    Page<PsychologicalSupport> findNearByPsychologicalSupport(
            Double latitude, Double longitude, Pageable pageable, Double radius);

    Page<SocialSupport> findNearBySocialSupport(
            Double latitude, Double longitude, Pageable pageable, Double radius, SocialSupportType type);

    Page<PsychologicalSupport> findPsychologicalSupportByTags(Set<PsychologicalSupportTag> tags, Pageable pageable);

	List<FinancialSupport> findFavoriteFinancialSupport();

	List<SocialSupport> findFavoriteSocialSupport();

	List<PsychologicalSupport> findFavoritePsychologicalSupport();

	FinancialSupport updateIsFavoriteFinancialSupport(UUID id, Boolean isFavorite);

	SocialSupport updateIsFavoriteSocialSupport(UUID id, Boolean isFavorite);

	PsychologicalSupport updateIsFavoritePsychologicalSupport(UUID id, Boolean isFavorite);


}
