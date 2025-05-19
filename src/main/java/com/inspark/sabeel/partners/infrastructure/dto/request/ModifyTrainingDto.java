package com.inspark.sabeel.partners.infrastructure.dto.request;

import com.inspark.sabeel.partners.domain.enums.AudienceType;
import com.inspark.sabeel.partners.domain.enums.OpportunityType;
import com.inspark.sabeel.partners.domain.enums.TrainingCost;
import com.inspark.sabeel.partners.domain.enums.TrainingRequirement;
import com.inspark.sabeel.shared.entity.Location;

import java.time.LocalDate;

public record ModifyTrainingDto(
	String id,
	String title,
	String description,
	String domain,
	AudienceType targetAudience,
	String villageName,
	Location location,
	Integer score,
	TrainingCost cost,
	LocalDate startDate,
	Integer durationInDays,
	TrainingRequirement requirement,
	Boolean isFavorite,
	OpportunityType type) {}
