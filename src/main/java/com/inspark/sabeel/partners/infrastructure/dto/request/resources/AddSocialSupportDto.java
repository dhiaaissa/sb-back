package com.inspark.sabeel.partners.infrastructure.dto.request.resources;

import java.time.LocalDate;
import java.util.UUID;

public record AddSocialSupportDto(
    String name,
    String description,
    UUID partnerId,
    String city,
    String offeredServices,
    String address,
    String organizer,
    String link,
    LocalDate date) {}
