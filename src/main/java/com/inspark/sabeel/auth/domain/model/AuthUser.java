package com.inspark.sabeel.auth.domain.model;

import com.inspark.sabeel.auth.domain.enums.Role;
import java.util.List;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AuthUser {
  private String id;
  private String firstName;
  private String lastName;
  private String email;
  private List<Role> roles;
  private String password;
  private boolean enabled;
  private boolean emailVerified;
  private long lastConnectionTimestamp;
}
