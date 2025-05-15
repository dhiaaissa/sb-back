package com.inspark.sabeel.favorite.domain.service;

import com.inspark.sabeel.exception.NotFoundException;
import com.inspark.sabeel.favorite.domain.enums.FavoriteType;
import com.inspark.sabeel.favorite.domain.model.Favorite;
import com.inspark.sabeel.favorite.domain.port.input.FavoriteUseCases;
import com.inspark.sabeel.favorite.domain.port.output.FavoriteRepositoryPort;
import com.inspark.sabeel.shared.annotation.DomainService;
import com.inspark.sabeel.users.domain.model.User;
import com.inspark.sabeel.users.domain.port.output.Users;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;

@DomainService
@RequiredArgsConstructor
public class FavoriteService implements FavoriteUseCases {
  private final FavoriteRepositoryPort favoriteRepositoryPort;
  private final Users users;

  @Override
  public Favorite addFavorite(Favorite favorite, UUID userId) {
    User user =
        users
            .findById(userId)
            .orElseThrow(
                () ->
                    new NotFoundException(NotFoundException.NotFoundExceptionType.USER_NOT_FOUND));
    return favoriteRepositoryPort.saveFavorite(favorite, user);
  }

  @Override
  @SuppressWarnings("unchecked")
  public <T> List<T> getAllFavoritesByType(FavoriteType favoriteType, UUID userId) {
    return (List<T>) favoriteRepositoryPort.getAllFavoritesByType(favoriteType, userId);
  }

  @Override
  public void removeFavorite(UUID itemId, UUID userId) {
    if (!isFavorite(itemId, userId)) {
      throw new NotFoundException(NotFoundException.NotFoundExceptionType.FAVORITE_ITEM_NOT_FOUND);
    }
    favoriteRepositoryPort.deleteFavorite(itemId);
  }

  @Override
  public Boolean isFavorite(UUID itemId, UUID userId) {
    return favoriteRepositoryPort.isExsisted(itemId, userId);
  }
}
