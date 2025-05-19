package com.inspark.sabeel.partners.infrastructure.dto.request;

import com.inspark.sabeel.partners.domain.enums.*;
import com.inspark.sabeel.shared.entity.Location;

import java.util.UUID;

public record ModifyJobOfferDto(
	UUID id,
	String title,
	String description,
	String domain,
	AudienceType targetAudience,
	EmploymentType employmentType,
	Integer score,
	Location location,
	JobOfferType jobOfferType,
	Boolean isFavorite,
	DiplomaType requiredDiploma,
	OpportunityType type) {}
