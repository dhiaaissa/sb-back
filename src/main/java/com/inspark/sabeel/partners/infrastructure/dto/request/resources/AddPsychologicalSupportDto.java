package com.inspark.sabeel.partners.infrastructure.dto.request.resources;

import com.inspark.sabeel.partners.domain.enums.resources.PsychologicalSupportType;
import java.util.UUID;

public record AddPsychologicalSupportDto(
    String name,
    String description,
    UUID partnerId,
    String city,
    String offeredServices,
    String target,
    String accessMode,
    PsychologicalSupportType type,
    String trackingType,
    String duration,
    String responsible) {}
