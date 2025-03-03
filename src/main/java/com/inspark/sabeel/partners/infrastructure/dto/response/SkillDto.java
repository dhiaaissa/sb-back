package com.inspark.sabeel.partners.infrastructure.dto.response;

import java.util.UUID;

public record SkillDto(
    UUID id, String name, int profileUsageCount, int jobOfferUsageCount, double popularityScore) {}
