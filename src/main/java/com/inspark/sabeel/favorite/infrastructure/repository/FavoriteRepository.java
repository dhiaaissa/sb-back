package com.inspark.sabeel.favorite.infrastructure.repository;

import com.inspark.sabeel.favorite.domain.enums.FavoriteType;
import com.inspark.sabeel.favorite.infrastructure.entity.FavoriteEntity;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FavoriteRepository extends JpaRepository<FavoriteEntity, UUID> {
  List<FavoriteEntity> findAllByUsers_IdAndFavoriteType(UUID userId, FavoriteType favoriteType);

  Optional<FavoriteEntity> findFirstByItemIdAndUsers_Id(UUID itemId, UUID userId);

  Boolean existsByItemIdAndUsers_Id(UUID itemId, UUID userId);

  Optional<FavoriteEntity> findByItemId(UUID itemId);
}
