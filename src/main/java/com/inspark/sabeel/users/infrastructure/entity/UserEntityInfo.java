package com.inspark.sabeel.users.infrastructure.entity;

import java.time.Instant;
import java.util.Set;
import java.util.UUID;

/** Projection for {@link UserEntity} */
public interface UserEntityInfo {
  UUID getId();

  Set<FollowEntityInfo> getFollowers();

  Set<FollowEntityInfo> getFollowing();

  /** Projection for {@link FollowEntity} */
  public interface FollowEntityInfo {
    UUID getId();

    SimpleUserEntityInfo getFollower();

    SimpleUserEntityInfo getFollowed();

    Instant getFollowedAt();
  }

  /** Projection for {@link UserEntity} */
  interface SimpleUserEntityInfo {
    UUID getId();

    String getFullName();

    String getFirstName();

    String getLastName();

    String getProfilePicture();
  }
}
