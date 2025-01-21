package com.inspark.sabeel.users.domain.model;

import com.inspark.sabeel.auth.domain.model.Role;
import com.inspark.sabeel.exception.ForbiddenException;
import com.inspark.sabeel.shared.AbstractAuditingModel;
import com.inspark.sabeel.users.domain.enums.Gender;
import com.inspark.sabeel.users.domain.enums.NotificationPreference;
import com.inspark.sabeel.users.infrastructure.entity.PhoneNumber;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static org.springframework.util.StringUtils.capitalize;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class User extends AbstractAuditingModel {
  private UUID id;
  private String firstName;
  private String lastName;
  private String provider;
  private String providerId;
  private String email;
  private String password;
  private PhoneNumber phoneNumber;
  private String profilePicture;
  private Gender gender;
  private String country;
  private String address;
  private LocalDate dateOfBirth;
  private Short failedLoginAttempts;
  private Instant lockoutTime;
  private boolean agreedToTerms;
  private boolean enabled;
  private boolean emailVerified;
  private boolean accountLocked;
  private NotificationPreference notificationPreference;
  private List<Role> roles = new ArrayList<>();

  public String getFullName() {
    return capitalize(firstName) + " " + capitalize(lastName);
  }
}
