package com.inspark.sabeel.partners.infrastructure.dto.response.resources;

import com.inspark.sabeel.partners.domain.enums.ResourceType;
import com.inspark.sabeel.partners.infrastructure.dto.response.PartnerForOpportunityDto;
import com.inspark.sabeel.shared.entity.Location;
import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

public record PsychologicalSupportResponseDto(
        UUID id,
        String name,
        String link,
        String resourceCity,
        String target,
        Location location,
        LocalDate date,
        int duration,
        String responsible,

		ResourceType resourceType,
        PartnerForOpportunityDto partner,
		Boolean isFavorite,
		Integer score,
        Instant createdAt,
        Instant updatedAt) {}
