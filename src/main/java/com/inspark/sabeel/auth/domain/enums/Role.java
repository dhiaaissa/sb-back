package com.inspark.sabeel.auth.domain.enums;

import java.util.Optional;

public enum Role {
  SUPER_ADMIN,
  ADMIN,
  USER;

  public static Optional<Role> fromString(String roleStr) {
    for (Role role : Role.values()) {
      if (role.name().equalsIgnoreCase(roleStr)) {
        return Optional.of(role);
      }
    }
    return Optional.empty();
  }
}
