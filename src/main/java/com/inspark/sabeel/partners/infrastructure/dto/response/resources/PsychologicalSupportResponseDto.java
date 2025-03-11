package com.inspark.sabeel.partners.infrastructure.dto.response.resources;

import com.inspark.sabeel.partners.domain.enums.resources.PsychologicalSupportType;
import com.inspark.sabeel.partners.infrastructure.dto.response.PartnerForOpportunityDto;
import java.util.UUID;

public record PsychologicalSupportResponseDto(
        UUID id,
        String name,
        String description,
        PsychologicalSupportType type,
        String city,
        String offeredServices,
        String target,
        String accessMode,
        String trackingType,
        String duration,
        String responsible,
        PartnerForOpportunityDto partner) {}
