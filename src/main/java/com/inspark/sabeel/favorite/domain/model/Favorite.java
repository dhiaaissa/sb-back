package com.inspark.sabeel.favorite.domain.model;

import com.inspark.sabeel.favorite.domain.enums.FavoriteType;
import com.inspark.sabeel.partners.domain.model.*;
import com.inspark.sabeel.shared.AbstractAuditingModel;
import com.inspark.sabeel.users.domain.model.User;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@RequiredArgsConstructor
public class Favorite extends AbstractAuditingModel {
  private UUID id;
  private User user;
  private FavoriteType favoriteType;
  private UUID itemId;
}
