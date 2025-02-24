package com.inspark.sabeel.users.domain.port.output;

import com.inspark.sabeel.auth.domain.enums.Locale;
import com.inspark.sabeel.auth.domain.model.AuthUser;
import com.inspark.sabeel.users.domain.enums.NotificationPreference;
import com.inspark.sabeel.users.domain.model.User;
import com.inspark.sabeel.users.infrastructure.dto.request.UpdateProfileRequest;

import java.util.Optional;
import java.util.UUID;

public interface Users {

    Optional<User> findById(UUID id);

    void createFromAuthUser(AuthUser user);

    void createAdminFromAuthUser(AuthUser user);

    Optional<User> findByEmail(String email);

    void deleteById(UUID id);

    User update(User user);

    User updateProfile(UpdateProfileRequest updateProfileRequest);

  void updateNotificationPreference(
      UUID id, User user, NotificationPreference notificationPreference);

  void updateLocale(String id, Locale locale);

  void updateAdminLocale(String id, Locale locale);
}
