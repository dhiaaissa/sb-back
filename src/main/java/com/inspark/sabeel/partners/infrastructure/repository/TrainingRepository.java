package com.inspark.sabeel.partners.infrastructure.repository;

import com.inspark.sabeel.partners.domain.enums.OpportunityType;
import com.inspark.sabeel.partners.infrastructure.entity.TrainingEntity;
import java.util.List;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface TrainingRepository
        extends JpaRepository<TrainingEntity, UUID>, JpaSpecificationExecutor<TrainingEntity> {

    /**
     * Find nearby trainings earth_distance function is used to calculate the distance between two
     * points on the Earth ll_to_earth function is used to convert latitude and longitude to a point
     * on the Earth
     */
    @Query(
            value = "SELECT to FROM TrainingEntity to "
                    + "JOIN FETCH to.location loc "
                    + "WHERE earth_distance("
                    + "ll_to_earth(:userLatitude, :userLongitude), "
                    + "ll_to_earth(loc.latitude, loc.longitude)) <= :distanceInMeters")
    Page<TrainingEntity> findNearbyTrainings(
            @Param("userLatitude") Double userLatitude,
            @Param("userLongitude") Double userLongitude,
            @Param("distanceInMeters") Double distanceInMeters,
            Pageable pageable);

    @Query("SELECT t.location.city, COUNT(t) FROM TrainingEntity t GROUP BY t.location.city")
    List<Object[]> countByLocationCity();

    @Query("SELECT t.location.city, COUNT(t) FROM TrainingEntity t WHERE t.type = :type GROUP BY t.location.city")
    List<Object[]> countByCityAndType(@Param("type") OpportunityType type);

    Long countByPartnerId(UUID id);

	@Query("SELECT t FROM TrainingEntity t WHERE t.isFavorite = :isFavorite")
	List<TrainingEntity> findFavoriteTrainings( @Param("isFavorite") boolean isFavorite);

}
