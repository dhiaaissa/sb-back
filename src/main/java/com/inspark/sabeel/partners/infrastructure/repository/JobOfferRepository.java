package com.inspark.sabeel.partners.infrastructure.repository;

import com.inspark.sabeel.partners.domain.enums.OpportunityType;
import com.inspark.sabeel.partners.infrastructure.entity.JobOfferEntity;
import java.util.List;
import java.util.UUID;

import com.inspark.sabeel.partners.infrastructure.entity.OpportunityEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface JobOfferRepository
        extends JpaRepository<JobOfferEntity, UUID>, JpaSpecificationExecutor<JobOfferEntity> {

    /**
     * Find nearby job offers earth_distance function is used to calculate the distance between two
     * points on the Earth ll_to_earth function is used to convert latitude and longitude to a point
     * on the Earth
     */
    @Query(
            value = "SELECT jo FROM JobOfferEntity jo "
                    + "JOIN FETCH jo.location loc "
                    + "WHERE earth_distance("
                    + "ll_to_earth(:userLatitude, :userLongitude), "
                    + "ll_to_earth(loc.latitude, loc.longitude)) <= :distanceInMeters")
    Page<JobOfferEntity> findNearbyJobOffers(
            @Param("userLatitude") Double userLatitude,
            @Param("userLongitude") Double userLongitude,
            @Param("distanceInMeters") Double distanceInMeters,
            Pageable pageable);

    @Query("SELECT o.location.city, COUNT(o) FROM JobOfferEntity o GROUP BY o.location.city")
    List<Object[]> countByLocationCity();

    @Query("SELECT o.location.city, COUNT(o) FROM JobOfferEntity o WHERE o.type = :type GROUP BY o.location.city")
    List<Object[]> countByCityAndType(@Param("type") OpportunityType type);

    Long countByPartnerId(UUID id);

	@Query("SELECT o FROM JobOfferEntity o WHERE o.isFavorite = :isFavorite")
	List<JobOfferEntity> findFavoriteJobOffers( @Param("isFavorite") boolean isFavorite);

}
