package com.inspark.sabeel.favorite.infrastructure.dto.request;

import com.inspark.sabeel.favorite.domain.enums.FavoriteType;

import java.util.UUID;

public record FavoriteRequestDTO(
	UUID userId,
	UUID ItemId,
	FavoriteType favoriteType) {}
