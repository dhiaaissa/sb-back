package com.inspark.sabeel.favorite.infrastructure.repository;

import com.inspark.sabeel.favorite.infrastructure.entity.FavoriteJobOfferEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

public interface FavoriteJobOfferRepository extends JpaRepository<FavoriteJobOfferEntity, UUID>, JpaSpecificationExecutor<FavoriteJobOfferEntity> {

	/**
	 * Add a favorite job offer for a user.
	 *
	 * @param jobOfferId the ID of the job offer
	 * @param userId     the ID of the user
	 */
	@Modifying
	@Query("INSERT INTO FavoriteJobOfferEntity (user, jobOffer, favoritedAt) " +
		"SELECT u, j, CURRENT_TIMESTAMP " +
		"FROM UserEntity u, JobOfferEntity j " +
		"WHERE u.id = :userId AND j.id = :jobOfferId")
	void addFavoriteJobOffer(@Param("jobOfferId") UUID jobOfferId, @Param("userId") UUID userId);

//	/**
//	 * Remove a favorite job offer for a user.
//	 *
//	 * @param jobOfferId the ID of the job offer
//	 * @param userId     the ID of the user
//	 */
//	@Modifying
//	@Query("DELETE FROM FavoriteJobOfferEntity f WHERE f.jobOffer.id = :jobOfferId AND f.user.id = :userId")
//	void removeFavoriteJobOffer(@Param("jobOfferId") UUID jobOfferId, @Param("userId") UUID userId);

	/**
	 * Check if a job offer is favorited by a user.
	 *
	 * @param userId     the ID of the user
	 * @param jobOfferId the ID of the job offer
	 * @return true if the job offer is favorited, false otherwise
	 */
	@Query("SELECT COUNT(f) > 0 FROM FavoriteJobOfferEntity f WHERE f.user.id = :userId AND f.jobOffer.id = :jobOfferId")
	boolean isJobOfferFavorited(@Param("userId") UUID userId, @Param("jobOfferId") UUID jobOfferId);

	/**
	 * Get all favorite job offers for a user.
	 *
	 * @param userId the ID of the user
	 * @return a list of favorite job offers
	 */
	@Query("SELECT f FROM FavoriteJobOfferEntity f WHERE f.user.id = :userId")
	List<FavoriteJobOfferEntity> getFavoriteJobOffers(@Param("userId") UUID userId);

}
