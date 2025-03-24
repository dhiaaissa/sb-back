package com.inspark.sabeel.matching.infrastructure.repository;

import com.inspark.sabeel.matching.infrastructure.entity.MatchedJobOfferEntity;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface MatchedJobOfferRepository extends JpaRepository<MatchedJobOfferEntity, UUID> {
    List<MatchedJobOfferEntity> findByUserId(UUID userId);

    @Query("SELECT COUNT(DISTINCT m.user.id) FROM MatchedJobOfferEntity m")
    long countDistinctUsersWithMatches();

    @Query("SELECT jo.domain as domain, COUNT(mjo) as count "
            + "FROM MatchedJobOfferEntity mjo "
            + "JOIN mjo.jobOffer jo "
            + "GROUP BY jo.domain "
            + "ORDER BY count DESC LIMIT 10")
    List<Object[]> countMatchedJobOffersByDomain();

    @Query("SELECT o.jobOffer.location.city, COUNT(o) FROM MatchedJobOfferEntity o GROUP BY o.jobOffer.location.city")
    List<Object[]> countByLocationCity();
}
