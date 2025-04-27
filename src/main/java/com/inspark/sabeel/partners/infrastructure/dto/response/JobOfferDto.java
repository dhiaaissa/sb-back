package com.inspark.sabeel.partners.infrastructure.dto.response;

import com.inspark.sabeel.partners.domain.enums.*;
import com.inspark.sabeel.shared.entity.Location;
import java.time.Instant;
import java.util.UUID;

public record JobOfferDto(
        UUID id,
        PartnerForOpportunityDto partner,
        String title,
        String description,
        String domain,
        OpportunityType type,
        AudienceType targetAudience,
        EmploymentType employmentType,
        JobOfferType jobOfferType,
        Location location,
        Integer score,
		Boolean isFavorite,
        DiplomaType requiredDiploma,
        Instant createdAt,
        Instant updatedAt) {}
