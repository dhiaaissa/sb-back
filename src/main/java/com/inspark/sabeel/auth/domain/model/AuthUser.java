package com.inspark.sabeel.auth.domain.model;

import com.inspark.sabeel.auth.domain.enums.Locale;
import com.inspark.sabeel.auth.domain.enums.Role;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AuthUser {
  private String id;
  private String firstName;
  private String lastName;
  private String fullName;
  private String username;
  private String email;
  private List<Role> roles;
  private String password;
  private Locale locale;
  private String phoneNumber;
  private String profilePicture;
  private boolean enabled;
  private boolean emailVerified;
  private Instant createdAt;
  private Map<String, List<String>> attributes;

  public String getFullName() {
    return this.firstName + " " + this.lastName;
  }
}
