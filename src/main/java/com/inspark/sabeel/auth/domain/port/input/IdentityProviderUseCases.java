package com.inspark.sabeel.auth.domain.port.input;

import com.inspark.sabeel.auth.domain.enums.Role;
import com.inspark.sabeel.auth.domain.model.AuthUser;
import java.util.List;
import java.util.Optional;

public interface IdentityProviderUseCases {

  /**
   * Creates a new user record.
   *
   * @param authUser The user details to create.
   * @return The created user.
   */
  AuthUser create(AuthUser authUser);

  /**
   * Updates an existing user record.
   *
   * @param authUser The updated user details.
   * @return The updated user.
   */
  AuthUser update(AuthUser authUser);

  /**
   * Retrieves a user by their ID.
   *
   * @param id The user's ID.
   * @return The requested user.
   */
  AuthUser findById(String id);

  AuthUser findByEmail(String email);

  Optional<AuthUser> findByUsername(String username);

  /**
   * Example Usage: List<AuthUser> user =
   * identityProvider.findByCustomAttribute("username=inspark");
   */
  List<AuthUser> findByCustomAttribute(String query);

  List<AuthUser> findByRole(Role role);

  List<AuthUser> findByGroup(String role);

  /**
   * Retrieves all users with specified roles.
   *
   * @param roles The roles to filter users by.
   * @return A list of users with the specified roles.
   */
  List<AuthUser> findAll(List<String> roles);

  /**
   * Enables a user's active status.
   *
   * @param userId The ID of the user to enable.
   * @return The user with the enabled status.
   */
  AuthUser enableUser(String userId);

  /**
   * Disables a user's active status.
   *
   * @param userId The ID of the user to disable.
   * @return The user with the disabled status.
   */
  AuthUser disableUser(String userId);

  /**
   * Deletes a user from the system.
   *
   * @param userId The ID of the user to delete.
   */
  void deleteById(String userId);
}
