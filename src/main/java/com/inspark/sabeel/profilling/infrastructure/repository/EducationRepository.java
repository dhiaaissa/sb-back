package com.inspark.sabeel.profilling.infrastructure.repository;

import com.inspark.sabeel.partners.domain.enums.DiplomaType;
import com.inspark.sabeel.profilling.infrastructure.entity.EducationEntity;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EducationRepository extends JpaRepository<EducationEntity, UUID> {
    Optional<EducationEntity> findByUserId(UUID userId);

    long countByTypeOfEducation(DiplomaType typeOfEducation);

    // Count users with a diploma (all education types except NONE)
    long countByTypeOfEducationNot(DiplomaType typeOfEducation);
}
