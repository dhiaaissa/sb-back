package com.inspark.sabeel.partners.infrastructure.dto.response.resources;

import com.inspark.sabeel.partners.domain.enums.ResourceType;
import com.inspark.sabeel.partners.domain.enums.resources.SocialSupportType;
import com.inspark.sabeel.partners.infrastructure.dto.response.PartnerForOpportunityDto;
import com.inspark.sabeel.shared.entity.Location;
import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

public record SocialSupportResponseDto(
        UUID id,
        String name,
        String description,
        String link,
        SocialSupportType type,
        String resourceCity,
        String offeredServices,
        String organizer,
        Location location,
        LocalDate date,

		ResourceType resourceType,
        PartnerForOpportunityDto partner,
		Boolean isFavorite,
		Integer score,
        Instant createdAt,
        Instant updatedAt) {}
