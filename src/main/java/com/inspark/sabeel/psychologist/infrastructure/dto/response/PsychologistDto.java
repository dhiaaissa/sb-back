package com.inspark.sabeel.psychologist.infrastructure.dto.response;

import java.time.Instant;

public record PsychologistDto(
        String id,
        String firstName,
        String lastName,
        String email,
        String address,
        String phoneNumber,
        Instant createdAt,
        Instant updatedAt,
        short version) {}
