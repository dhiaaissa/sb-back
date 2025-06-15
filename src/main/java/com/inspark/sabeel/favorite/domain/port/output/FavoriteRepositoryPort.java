package com.inspark.sabeel.favorite.domain.port.output;

import com.inspark.sabeel.favorite.domain.enums.FavoriteType;
import com.inspark.sabeel.favorite.domain.model.Favorite;
import com.inspark.sabeel.users.domain.model.User;
import java.util.List;
import java.util.UUID;

public interface FavoriteRepositoryPort {

  Favorite saveFavorite(Favorite favorite, User user);

  List<?> getAllFavoritesByType(FavoriteType favoriteType, UUID userId);

  Boolean verifyIsPresent(UUID itemId, FavoriteType favoriteType);

  void deleteFavorite(UUID itemId);

  Boolean isExsisted(UUID itemId, UUID userId);
}
