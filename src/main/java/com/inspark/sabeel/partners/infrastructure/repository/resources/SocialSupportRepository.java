package com.inspark.sabeel.partners.infrastructure.repository.resources;

import com.inspark.sabeel.partners.domain.enums.resources.SocialSupportType;
import com.inspark.sabeel.partners.infrastructure.entity.SocialSupportEntity;
import java.util.List;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface SocialSupportRepository
        extends JpaRepository<SocialSupportEntity, UUID>, JpaSpecificationExecutor<SocialSupportEntity> {
    List<SocialSupportEntity> findAllByPartnerId(UUID partnerId);

    @Query(
            value = "SELECT jo FROM SocialSupportEntity jo "
                    + "JOIN FETCH jo.location loc "
                    + "WHERE earth_distance("
                    + "ll_to_earth(:latitude, :longitude), "
                    + "ll_to_earth(loc.latitude, loc.longitude)) <= :radiusInMeters AND jo.type=:type")
    Page<SocialSupportEntity> findNearbySocialSupport(
            @Param("latitude") Double latitude,
            @Param("longitude") Double longitude,
            @Param("radiusInMeters") Double radiusInMeters,
            @Param("type") SocialSupportType type,
            Pageable pageable);

    Long countByPartnerId(UUID id);

	@Query("SELECT o FROM SocialSupportEntity o WHERE o.isFavorite = :isFavorite")
	List<SocialSupportEntity> findFavoriteSocialSupport(@Param("isFavorite") boolean isFavorite);
}
