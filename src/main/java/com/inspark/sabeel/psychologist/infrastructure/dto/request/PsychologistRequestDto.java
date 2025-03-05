package com.inspark.sabeel.psychologist.infrastructure.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record PsychologistRequestDto(
        @NotBlank String firstName,
        @NotBlank String lastName,
        @Email String email,
        String address,
        String phoneNumber) {}
