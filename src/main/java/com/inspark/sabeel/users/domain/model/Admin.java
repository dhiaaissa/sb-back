package com.inspark.sabeel.users.domain.model;

import com.inspark.sabeel.auth.domain.enums.Locale;
import com.inspark.sabeel.users.domain.enums.NotificationPreference;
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
public class Admin {
  private UUID id;
  private String firstName;
  private String lastName;
  private String username;
  private String email;
  private String phoneNumber;
  private String profilePicture;
  private Locale locale;
  private NotificationPreference notificationPreference;
}
