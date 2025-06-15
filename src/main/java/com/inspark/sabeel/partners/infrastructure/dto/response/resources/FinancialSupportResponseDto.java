package com.inspark.sabeel.partners.infrastructure.dto.response.resources;

import com.inspark.sabeel.partners.domain.enums.ResourceType;
import com.inspark.sabeel.partners.domain.enums.resources.FinancialSupportType;
import com.inspark.sabeel.partners.infrastructure.dto.response.PartnerForOpportunityDto;
import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

public record FinancialSupportResponseDto(
        UUID id,
        String name,
        String description,
        FinancialSupportType type,
        LocalDate startDate,
        LocalDate endDate,
        String link,
		ResourceType resourceType,
        PartnerForOpportunityDto partner,
		Boolean isFavorite,
        Instant createdAt,
        Instant updatedAt,
		Integer score) {}
