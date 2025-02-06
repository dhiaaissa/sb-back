package com.inspark.sabeel.auth.domain.port.output;

import com.inspark.sabeel.auth.domain.model.AccessToken;
import com.inspark.sabeel.auth.domain.model.AuthUser;
import com.inspark.sabeel.exception.AuthorizationException;
import com.inspark.sabeel.exception.NotFoundException;
import java.util.List;
import java.util.Optional;

public interface Authorizations {
  AccessToken signIn(String username, String password);

  AuthUser signUp(AuthUser authUser);

  AccessToken refreshToken(String refreshToken) throws AuthorizationException, NotFoundException;

  Optional<AuthUser> getById(String id);

  List<AuthUser> getAll(List<String> roles);

  Optional<AuthUser> getByEmail(String id);

  AuthUser create(AuthUser user);

  AuthUser update(AuthUser user);

  AuthUser resetPassword(String email, String password);

  AuthUser changePassword(String token, String oldPassword, String newPassword);

  void delete(String id);

  AuthUser activateAccount(String email);

  AuthUser toggle(String userId);

  void logout(String userId);
}
