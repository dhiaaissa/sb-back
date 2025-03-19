package com.inspark.sabeel.profilling.infrastructure.dto.response;

import com.inspark.sabeel.profilling.domain.enums.TypeOfEducation;

import java.util.UUID;

public record EducationResponseDTO(
    UUID id, String levelOfEducation, TypeOfEducation typeOfEducation) {}
