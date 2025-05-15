package com.inspark.sabeel.favorite.infrastructure.entity;

import com.inspark.sabeel.favorite.domain.enums.FavoriteType;
import com.inspark.sabeel.partners.infrastructure.entity.*;
import com.inspark.sabeel.shared.AbstractAuditingEntity;
import com.inspark.sabeel.users.infrastructure.entity.UserEntity;
import jakarta.persistence.*;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@Entity
@Table(name = "favorites")
public class FavoriteEntity extends AbstractAuditingEntity {
  @Id @GeneratedValue private UUID id;

  @Enumerated(EnumType.STRING)
  @Column(name = "favorite_type", nullable = false)
  private FavoriteType favoriteType;

  @Column(name = "item_id", nullable = false)
  private UUID itemId;

  @ManyToOne
  @JoinColumn(name = "user_id", nullable = false)
  private UserEntity users;
}
