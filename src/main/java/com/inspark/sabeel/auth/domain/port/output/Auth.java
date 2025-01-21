package com.inspark.sabeel.auth.domain.port.output;

import com.inspark.sabeel.auth.domain.model.AccessToken;
import com.inspark.sabeel.auth.domain.model.AuthCode;
import com.inspark.sabeel.users.domain.model.User;
import java.util.Optional;

public interface Auth {

  User signUp(User authUser);

  void activateAccount(AuthCode authCode, User user);

  AccessToken signIn(String email, String password, boolean rememberMe);

  void changePassword(User user, String newPassword);

  Optional<User> findByEmail(String email);

  AccessToken refreshToken(String refreshToken);
}
