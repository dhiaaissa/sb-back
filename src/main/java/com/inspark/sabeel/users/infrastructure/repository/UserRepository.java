package com.inspark.sabeel.users.infrastructure.repository;

import com.inspark.sabeel.users.infrastructure.entity.UserEntity;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, UUID>, JpaSpecificationExecutor<UserEntity> {
    Optional<UserEntity> findByEmail(String email);

    @Query("SELECT u.location.city, COUNT(u) FROM UserEntity u GROUP BY u.location.city")
    List<Object[]> countByLocationCity();

    @Query("SELECT s.name, COUNT(u) FROM UserEntity u JOIN u.skills s GROUP BY s.name")
    List<Object[]> countBySkill();

    @Query("SELECT u.gender, COUNT(u) FROM UserEntity u GROUP BY u.gender")
    List<Object[]> countByGender();

    @Query(
            """
	SELECT
		CASE
			WHEN (YEAR(CURRENT_DATE) - YEAR(u.dateOfBirth)) <= 20 THEN '≤20'
			WHEN (YEAR(CURRENT_DATE) - YEAR(u.dateOfBirth)) <= 25 THEN '21-25'
			WHEN (YEAR(CURRENT_DATE) - YEAR(u.dateOfBirth)) <= 30 THEN '26-30'
			ELSE '30+'
		END, COUNT(u)
	FROM UserEntity u
	GROUP BY CASE
			WHEN (YEAR(CURRENT_DATE) - YEAR(u.dateOfBirth)) <= 20 THEN '≤20'
			WHEN (YEAR(CURRENT_DATE) - YEAR(u.dateOfBirth)) <= 25 THEN '21-25'
			WHEN (YEAR(CURRENT_DATE) - YEAR(u.dateOfBirth)) <= 30 THEN '26-30'
			ELSE '30+'
		END
	""")
    List<Object[]> countByAgeGroups();

    @Query(
            """
		SELECT DISTINCT u FROM UserEntity u
		LEFT JOIN FETCH u.skills
		WHERE u.id NOT IN (SELECT DISTINCT m.user.id FROM MatchedJobOfferEntity m)
		""")
    @Transactional
    List<UserEntity> findUsersWithoutMatches();

    @Query(
            "SELECT FUNCTION('YEAR', u.createdAt), FUNCTION('MONTH', u.createdAt), COUNT(u) FROM UserEntity u GROUP BY FUNCTION('YEAR', u.createdAt), FUNCTION('MONTH', u.createdAt) ORDER BY FUNCTION('YEAR', u.createdAt), FUNCTION('MONTH', u.createdAt)")
    List<Object[]> countByMonth();
}
