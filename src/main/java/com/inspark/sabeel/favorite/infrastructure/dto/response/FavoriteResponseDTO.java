package com.inspark.sabeel.favorite.infrastructure.dto.response;

import java.util.UUID;

public record FavoriteResponseDTO(UUID id, UUID userId, UUID itemId, String favoriteType) {}
