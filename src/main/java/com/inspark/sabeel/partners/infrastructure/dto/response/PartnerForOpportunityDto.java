package com.inspark.sabeel.partners.infrastructure.dto.response;

import com.inspark.sabeel.partners.domain.enums.PartnerCategory;
import com.inspark.sabeel.partners.domain.enums.PartnerType;
import com.inspark.sabeel.shared.entity.Location;
import java.util.UUID;

public record PartnerForOpportunityDto(
        UUID id,
        String name,
        String partnerCity,
        Location location,
        String contactName,
        String contactOccupation,
        String contactPhone,
        String contactEmail,
        String field,
        PartnerCategory category,
        PartnerType type,
        String logo) {}
