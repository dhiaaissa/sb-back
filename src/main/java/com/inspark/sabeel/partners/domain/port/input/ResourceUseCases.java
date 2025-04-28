package com.inspark.sabeel.partners.domain.port.input;

import com.inspark.sabeel.partners.domain.enums.ResourceType;
import com.inspark.sabeel.partners.domain.enums.resources.SocialSupportType;
import com.inspark.sabeel.partners.domain.model.FinancialSupport;
import com.inspark.sabeel.partners.domain.model.PsychologicalSupport;
import com.inspark.sabeel.partners.domain.model.Resource;
import com.inspark.sabeel.partners.domain.model.SocialSupport;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/** Interface defining the use cases for managing resources. */
public interface ResourceUseCases {

    /**
     * Creates a new resource.
     *
     * @param resource the resource to create
     * @return the created resource
     */
    Resource create(Resource resource, UUID partnerId);

    /**
     * Updates an existing resource.
     *
     * @param resource the resource to update
     * @return the updated resource
     */
    Resource update(Resource resource, UUID partnerId);

    /**
     * Deletes a resource by its ID and type.
     *
     * @param resourceId the ID of the resource to delete
     * @param type the type of the resource
     */
    void deleteById(UUID resourceId, ResourceType type);

    /**
     * Deletes all resources managed by the implementing system. This operation removes all stored
     * resources without applying any filters or conditions.
     */
    void deleteAll();

    /**
     * Retrieves a resource by its ID and type.
     *
     * @param id the ID of the resource to retrieve
     * @param type the type of the resource
     * @return the retrieved resource
     */
    Resource getById(UUID id, ResourceType type);

    /**
     * Retrieves all resources of a specific type.
     *
     * @param type the type of resources to retrieve
     * @return a list of resources of the specified type
     */
    List<Resource> getAllByType(ResourceType type);

    /**
     * Retrieves all resources grouped by their type.
     *
     * @return a map with the type as the key and a list of resources as the value
     */
    Map<ResourceType, List<Resource>> getAllByTypeGrouped();

    /**
     * Retrieves a paginated list of social support resources based on a search query.
     *
     * @param search the search query
     * @param pageable the pagination information
     * @return a paginated list of social support resources
     */
    Page<SocialSupport> findAllSocialSupportPaginated(String search, Pageable pageable, SocialSupportType type);

    /**
     * Retrieves a paginated list of financial support resources based on a search query.
     *
     * @param search the search query
     * @param pageable the pagination information
     * @return a paginated list of financial support resources
     */
    Page<FinancialSupport> findAllFinancialSupportPaginated(String search, Pageable pageable);

    /**
     * Retrieves a paginated list of psychological support resources based on a search query.
     *
     * @param search the search query
     * @param pageable the pagination information
     * @return a paginated list of psychological support resources
     */
    Page<PsychologicalSupport> findAllPsychologicalSupportPaginated(String search, Pageable pageable);

    /**
     * Retrieves all resources associated with a specific partner ID.
     *
     * @param partnerId the ID of the partner
     * @return a map with the type as the key and a list of resources as the value
     */
    Map<ResourceType, List<Resource>> getAllByPartnerId(UUID partnerId);

    Page<PsychologicalSupport> findNearbyPsychologicalSupport(
            UUID userId,
            Pageable pageable,
            Double currentLatitude,
            Double currentLongitude,
            Boolean matchWithCurrentLocation,
            int radius);

    Page<SocialSupport> findNearbySocialSupport(
            UUID userId,
            Pageable pageable,
            Double currentLatitude,
            Double currentLongitude,
            Boolean matchWithCurrentLocation,
            int radius,
            SocialSupportType type);

    Page<PsychologicalSupport> getRecommendedPsychologicalSupport(UUID userId, Pageable pageable);

	List<FinancialSupport> findFavoriteFinancialSupport();

	List<SocialSupport> findFavoriteSocialSupport();

	List<PsychologicalSupport> findFavoritePsychologicalSupport();

	FinancialSupport updateIsFavoriteFinancialSupport(UUID id, Boolean isFavorite);

	SocialSupport updateIsFavoriteSocialSupport(UUID id, Boolean isFavorite);

	PsychologicalSupport updateIsFavoritePsychologicalSupport(UUID id, Boolean isFavorite);

}


