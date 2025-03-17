package com.inspark.sabeel.partners.infrastructure.dto.response.resources;

import com.inspark.sabeel.partners.infrastructure.dto.response.PartnerForOpportunityDto;
import java.util.UUID;

public record PsychologicalSupportResponseDto(
        UUID id,
        String name,
        String description,
        String link,
        String city,
        String target,
        String address,
        String responsible,
        PartnerForOpportunityDto partner) {}
