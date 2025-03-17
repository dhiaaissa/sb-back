package com.inspark.sabeel.partners.infrastructure.dto.response.resources;

import com.inspark.sabeel.partners.domain.enums.resources.SocialSupportType;
import com.inspark.sabeel.partners.infrastructure.dto.response.PartnerForOpportunityDto;
import java.time.LocalDate;
import java.util.UUID;

public record SocialSupportResponseDto(
        UUID id,
        String name,
        String description,
        String link,
        SocialSupportType type,
        String city,
        String offeredServices,
        String organizer,
        String address,
        LocalDate date,
        PartnerForOpportunityDto partner) {}
