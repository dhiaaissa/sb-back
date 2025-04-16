package com.inspark.sabeel.partners.infrastructure.dto.response;

import com.inspark.sabeel.partners.domain.enums.PartnerCategory;
import com.inspark.sabeel.partners.domain.enums.PartnerType;
import com.inspark.sabeel.shared.entity.Location;
import java.util.List;
import java.util.UUID;

public record PartnerResponseDto(
        UUID id,
        String name,
        String partnerCity,
        Location location,
        String contactName,
        String contactOccupation,
        String contactPhone,
        String contactEmail,
        PartnerCategory category,
        PartnerType type,
        String field,
        String geographicCoverage,
        List<String> supportTypes,
        String equalOpportunityPolicy,
        String plansToHireNextYear,
        Long ressourcesCount,
        Long opportunitiesCount,
        String logo,
        Boolean isUser) {}
