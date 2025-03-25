package com.inspark.sabeel.partners.domain.port.input;

import com.inspark.sabeel.cloudstorage.domain.model.Blob;
import com.inspark.sabeel.partners.domain.model.Partner;
import com.inspark.sabeel.partners.domain.model.PartnerProjection;
import java.util.List;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.multipart.MultipartFile;

/** Interface defining the use cases for managing Partner entities. */
public interface PartnerUseCases {

    /**
     * Saves a new Partner entity along with its logo.
     *
     * @param partner the Partner entity to save
     * @param logo the logo file to associate with the Partner
     * @return the saved Partner entity
     */
    Partner save(Partner partner, MultipartFile logo);

    /**
     * Updates an existing Partner entity along with its logo.
     *
     * @param partner the Partner entity to update
     * @param logo the new logo file to associate with the Partner
     * @return the updated Partner entity
     */
    Partner update(Partner partner, MultipartFile logo);

    /**
     * Deletes a Partner entity by its ID.
     *
     * @param id the UUID of the Partner entity to delete
     */
    void deleteById(UUID id);

    /**
     * Finds a Partner entity by its ID.
     *
     * @param id the UUID of the Partner entity to find
     * @return the found Partner entity
     */
    Partner findById(UUID id);

    /**
     * Finds all Partner entities with pagination and optional search criteria.
     *
     * @param search the search criteria to filter the results
     * @param pageable the pagination information
     * @return a Page containing the found Partner entities
     */
    Page<Partner> findAllPaginated(String search, Pageable pageable);

    /**
     * Finds all Partner entities by city with pagination.
     *
     * @param city the city to filter the results
     * @param pageable the pagination information
     * @return a Page containing the found Partner entities
     */
    Page<Partner> findAllPaginatedByCity(String city, Pageable pageable);

    /**
     * Finds all Partner entities.
     *
     * @return a list of all Partner entities
     */
    List<Partner> findAll();

    /**
     * Finds all Partner entities projected by a specific projection.
     *
     * @return a list of all Partner projections
     */
    List<PartnerProjection> findAllProjectedBy();

    /**
     * Updates the logo of a Partner entity.
     *
     * @param partnerId the UUID of the Partner entity to update
     * @param file the new logo file to associate with the Partner
     * @return the updated Blob containing the new logo
     */
    Blob updateLogo(UUID partnerId, MultipartFile file);

    /**
     * Deletes the logo of a Partner entity.
     *
     * @param partnerId the UUID of the Partner entity whose logo is to be deleted
     * @return true if the logo was successfully deleted, false otherwise
     */
    Boolean deleteLogo(UUID partnerId);
}
