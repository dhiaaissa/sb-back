package com.inspark.sabeel.profilling.infrastructure.dto.response;

import com.inspark.sabeel.partners.domain.enums.DiplomaType;
import java.util.UUID;

public record EducationResponseDTO(UUID id, String levelOfEducation, DiplomaType typeOfEducation) {}
