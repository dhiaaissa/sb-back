package com.inspark.sabeel.partners.infrastructure.repository.resources;

import com.inspark.sabeel.partners.infrastructure.entity.PsychologicalSupportEntity;
import java.util.List;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface PsychologicalSupportRepository
        extends JpaRepository<PsychologicalSupportEntity, UUID>, JpaSpecificationExecutor<PsychologicalSupportEntity> {
    List<PsychologicalSupportEntity> findAllByPartnerId(UUID partnerId);

    @Query(
            value = "SELECT jo FROM PsychologicalSupportEntity jo "
                    + "JOIN FETCH jo.location loc "
                    + "WHERE earth_distance("
                    + "ll_to_earth(:latitude, :longitude), "
                    + "ll_to_earth(loc.latitude, loc.longitude)) <= :radiusInMeters")
    Page<PsychologicalSupportEntity> findNearby(
            @Param("latitude") Double latitude,
            @Param("longitude") Double longitude,
            @Param("radiusInMeters") Double radiusInMeters,
            Pageable pageable);

    @Query(
            value = "SELECT jo FROM PsychologicalSupportEntity jo "
                    + "JOIN FETCH jo.location loc "
                    + "WHERE earth_distance("
                    + "ll_to_earth(:latitude, :longitude), "
                    + "ll_to_earth(loc.latitude, loc.longitude)) <= :distanceInMeters")
    Page<PsychologicalSupportEntity> findNearbyPsychologicalSupport(
            @Param("latitude") Double latitude,
            @Param("longitude") Double longitude,
            @Param("distanceInMeters") Double distanceInMeters,
            Pageable pageable);

    Long countByPartnerId(UUID id);

	@Query("SELECT o FROM PsychologicalSupportEntity o WHERE o.isFavorite = :isFavorite")
	List<PsychologicalSupportEntity> findFavoritePsychologicalSupport(@Param("isFavorite") boolean isFavorite);
}
