package com.inspark.sabeel.users.infrastructure.entity;

import static jakarta.persistence.EnumType.STRING;
import static org.springframework.util.StringUtils.capitalize;

import com.inspark.sabeel.auth.domain.enums.Locale;
import com.inspark.sabeel.shared.AbstractAuditingEntity;
import com.inspark.sabeel.users.domain.enums.NotificationPreference;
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
@Table(name = "admins")
public class AdminEntity extends AbstractAuditingEntity {
  @Id private UUID id;

  @Column(name = "firstName", nullable = false)
  private String firstName;

  @Column(name = "lastName", nullable = false)
  private String lastName;

  @Column(name = "email", nullable = false, unique = true)
  private String email;

  @Column(name = "username", nullable = false, unique = true)
  private String username;

  @Column(name = "phoneNumber")
  private String phoneNumber;

  @Column(name = "profilePicture")
  private String profilePicture;

  @Column(name = "locale")
  @Enumerated(STRING)
  private Locale locale;

  @Column(name = "notification_preference")
  @Enumerated(STRING)
  private NotificationPreference notificationPreference;

  public String getFullName() {
    return capitalize(firstName) + " " + capitalize(lastName);
  }

  @PrePersist
  @PreUpdate
  public void setEmailToLowerCase() {
    this.email = this.email.toLowerCase();
  }
}
