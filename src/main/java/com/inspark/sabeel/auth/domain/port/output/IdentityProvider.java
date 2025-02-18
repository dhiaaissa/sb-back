package com.inspark.sabeel.auth.domain.port.output;

import com.inspark.sabeel.auth.domain.enums.Role;
import com.inspark.sabeel.auth.domain.model.AuthUser;
import java.util.List;
import java.util.Optional;

public interface IdentityProvider {

  Optional<AuthUser> findById(String id);

  Optional<AuthUser> findByEmail(String email);

  List<AuthUser> findByGroup(String groupId);

  List<AuthUser> findAll(List<String> roles);

  AuthUser create(AuthUser user);

  AuthUser update(AuthUser user);

  Optional<AuthUser> findByUsername(String username);

  /**
   * Example Usage: Optional<AuthUser> user =
   * identityProvider.findByCustomAttribute("username=inspark");
   */
  List<AuthUser> findByCustomAttribute(String query);

  List<AuthUser> findByRole(Role role);

  void deleteById(String id);

  AuthUser disableUser(String id);

  AuthUser enableUser(String id);
}
