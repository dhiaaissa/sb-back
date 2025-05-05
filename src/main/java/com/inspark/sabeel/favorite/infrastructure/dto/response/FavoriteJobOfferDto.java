package com.inspark.sabeel.favorite.infrastructure.dto.response;

import com.inspark.sabeel.partners.infrastructure.dto.response.JobOfferDto;
import com.inspark.sabeel.users.infrastructure.dto.response.SimpleUserResponseDto;


import java.util.UUID;

public record FavoriteJobOfferDto(
	UUID id,
	JobOfferDto jobOffer,
	SimpleUserResponseDto user) {
}
