package com.inspark.sabeel.users.infrastructure.entity;

import static jakarta.persistence.EnumType.STRING;
import static org.springframework.util.StringUtils.capitalize;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.inspark.sabeel.auth.infrastructure.entity.RoleEntity;
import com.inspark.sabeel.shared.AbstractAuditingEntity;
import com.inspark.sabeel.users.domain.enums.Gender;
import com.inspark.sabeel.users.domain.enums.NotificationPreference;
import jakarta.persistence.*;
import java.security.Principal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Collection;
import java.util.Set;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@Entity
@Table(name = "users")
public class UserEntity extends AbstractAuditingEntity implements UserDetails, Principal {

    @Id
    @GeneratedValue
    private UUID id;

  @Column(name = "firstName", nullable = false)
  private String firstName;

  @Column(name = "provider", unique = true)
  private String provider;

  @Column(name = "failed_login_attempts")
  private Short failedLoginAttempts;

  @Column(name = "lockoutTime")
  private Instant lockoutTime;

  @Column(name = "providerId", unique = true)
  private String providerId;

  @Column(name = "lastName", nullable = false)
  private String lastName;

  @Column(name = "email", nullable = false, unique = true)
  private String email;

  @Column(name = "password", unique = true)
  @JsonIgnore
  @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
  private String password;

  @Column(name = "phoneNumber")
  @Embedded
  private PhoneNumber phoneNumber;

  @Column(name = "profilePicture")
  private String profilePicture;

  @Column(name = "emailVerified", nullable = false)
  private boolean emailVerified;

  @Column(name = "enabled", nullable = false)
  private boolean enabled;

  @Column(name = "accountLocked", nullable = false)
  private boolean accountLocked;

  @Column(name = "agreed_to_terms", nullable = false)
  private boolean agreedToTerms;

  @Column(name = "agreed_to_newsletter", nullable = false)
  private boolean agreedToNewsletter;

  @Column(name = "gender")
  @Enumerated(STRING)
  private Gender gender;


  @Column(name = "notification_preference")
  @Enumerated(STRING)
  private NotificationPreference notificationPreference;

  @Column(name = "country")
  private String country;

  @Column(name = "dateOfBirth")
  private LocalDate dateOfBirth;

  @Column(name = "address")
  private String address;

  @ManyToMany(fetch = FetchType.EAGER)
  @JoinTable(
      name = "users_roles",
      joinColumns = @JoinColumn(name = "user_id"),
      inverseJoinColumns = @JoinColumn(name = "role_id"))
  private Set<RoleEntity> roles;


  public String getFullName() {
    return capitalize(firstName) + " " + capitalize(lastName);
  }

  /**
   * Represents the name of the user which is the id of the user. This method is used in Spring
   * Security for authentication purposes. ---- In Spring Security, the `Principal` interface
   * represents the currently authenticated user. The `getName` method is used to retrieve the
   * unique identifier of the user, which in this case is the user's id. This id is inherited from
   * the `BaseEntity` class and is used to uniquely identify the user in the system. ----
   *
   * @return the id of the user as a String
   */
  @Override
  public String getName() {
    return getId().toString();
  }

  /**
   * Represents the authorities of the user. By default, the roles of the user are considered as
   * authorities. Authorities are the permissions or roles granted to the user. This method is used
   * in Spring Security for authorization purposes. ------- In Spring Security, the `UserDetails`
   * interface requires the implementation of the `getAuthorities` method. This method returns a
   * collection of `GrantedAuthority` objects, which represent the roles or permissions assigned to
   * the user. Here, we map each `RoleEntity` to a `SimpleGrantedAuthority` using the role's name.
   * This allows Spring Security to understand what roles or permissions the user has.
   *
   * @return a collection of authorities granted to the user
   */
  @Override
  public Collection<? extends GrantedAuthority> getAuthorities() {
    return this.roles.stream()
        .map(role -> new SimpleGrantedAuthority(role.getName().name()))
        .toList();
  }

  @Override
  public String getPassword() {
    return password;
  }

  /**
   * Returns the username of the user, which is the user's id. This method is used in Spring
   * Security for authentication purposes. ---- In Spring Security, the `UserDetails` interface
   * requires the implementation of the `getUsername` method. This method returns the username used
   * for authentication, which in this case is the user's email. The email is used as the unique
   * identifier for the user during the login process. ----
   *
   * @return the email of the user
   */
  @Override
  public String getUsername() {
    return getId().toString();
  }

  @Override
  public boolean isAccountNonExpired() {
    return true;
  }

  @Override
  public boolean isAccountNonLocked() {
    return !accountLocked;
  }

  @Override
  public boolean isCredentialsNonExpired() {
    return true;
  }

  @Override
  public boolean isEnabled() {
    return enabled;
  }

  @PrePersist
  @PreUpdate
  public void setEmailToLowerCase() {
    this.email = this.email.toLowerCase();
  }
}
