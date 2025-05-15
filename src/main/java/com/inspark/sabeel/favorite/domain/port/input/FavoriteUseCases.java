package com.inspark.sabeel.favorite.domain.port.input;

import com.inspark.sabeel.favorite.domain.enums.FavoriteType;
import com.inspark.sabeel.favorite.domain.model.Favorite;
import java.util.List;
import java.util.UUID;

public interface FavoriteUseCases {

  Favorite addFavorite(Favorite favorite, UUID userId);

  <T> List<T> getAllFavoritesByType(FavoriteType favoriteType, UUID userId);

  void removeFavorite(UUID itemId, UUID userId);

  Boolean isFavorite(UUID itemId, UUID userId);
}
