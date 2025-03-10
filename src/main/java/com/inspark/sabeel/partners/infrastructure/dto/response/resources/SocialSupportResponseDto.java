package com.inspark.sabeel.partners.infrastructure.dto.response.resources;

import com.inspark.sabeel.partners.infrastructure.dto.response.PartnerForOpportunityDto;
import java.util.UUID;

public record SocialSupportResponseDto(
    UUID id,
    String name,
    String description,
    String city,
    String offeredServices,
    String target,
    String accessMode,
    String link,
    PartnerForOpportunityDto partner) {}
