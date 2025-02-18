package com.inspark.sabeel.auth.infra.adapter;

import com.inspark.sabeel.auth.domain.enums.Locale;
import com.inspark.sabeel.auth.domain.enums.Role;
import com.inspark.sabeel.auth.domain.model.AuthUser;
import com.inspark.sabeel.auth.domain.port.output.IdentityProvider;
import com.inspark.sabeel.auth.infra.mapper.AuthMapper;
import com.inspark.sabeel.exception.ExistsException;
import com.inspark.sabeel.exception.NotFoundException;
import jakarta.validation.constraints.NotNull;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;
import java.util.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.keycloak.admin.client.CreatedResponseUtil;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.representations.idm.GroupRepresentation;
import org.keycloak.representations.idm.RoleRepresentation;
import org.keycloak.representations.idm.UserRepresentation;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * Make sure to enable <b>view-realm</b> and <b>manage-users</b> roles for the client service
 * account in keycloak
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class KeycloakUserAdapter implements IdentityProvider {

  private static final String DEFAULT_LOCALE = "ar";

  @Value("${keycloak.realm}")
  public String realm;

  private final Keycloak keycloak;
  private final AuthMapper authMapper;

  @Override
  public Optional<AuthUser> findById(String id) {
    UserRepresentation userRepresentation =
        keycloak.realm(realm).users().get(id).toRepresentation();

    if (userRepresentation == null) {
      return Optional.empty();
    }
    return Optional.of(mapUser(userRepresentation));
  }

  @Override
  public List<AuthUser> findByGroup(String groupName) {

    List<GroupRepresentation> groups = keycloak.realm(realm).groups().groups();
    GroupRepresentation group =
        groups.stream().filter(g -> g.getName().equals(groupName)).findFirst().orElseThrow();

    List<UserRepresentation> users = keycloak.realm(realm).groups().group(group.getId()).members();
    List<AuthUser> authUsers = new ArrayList<>();
    for (UserRepresentation user : users) {
      AuthUser mappedUser = mapUser(user);
      authUsers.add(mappedUser);
    }
    return authUsers;
  }

  @Override
  public List<AuthUser> findAll(List<String> roles) {
    List<UserRepresentation> users = keycloak.realm(realm).users().list();
    List<AuthUser> authUsers = new ArrayList<>();
    for (UserRepresentation user : users) {
      List<RoleRepresentation> userRoles =
          keycloak.realm(realm).users().get(user.getId()).roles().realmLevel().listEffective();
      List<Role> roleEnums = new ArrayList<>();
      for (RoleRepresentation roleRepresentation : userRoles) {
        if (roleRepresentation.getName().equals("default-roles-" + realm)) {
          Set<RoleRepresentation> defaultRoles =
              keycloak.realm(realm).rolesById().getRoleComposites(roleRepresentation.getId());
          for (RoleRepresentation defaultRole : defaultRoles) {
            roleEnums.add(Role.fromString(defaultRole.getName()).orElse(null));
          }
        } else {
          roleEnums.add(Role.fromString(roleRepresentation.getName()).orElse(null));
        }
      }
      roleEnums = roleEnums.stream().filter(Objects::nonNull).toList();

      if (!roles.isEmpty()
          && roleEnums.stream().anyMatch(role -> roles.contains(role.toString()))) {
        AuthUser mappedUser = mapUser(user);
        authUsers.add(mappedUser);
      }
    }
    return authUsers;
  }

  @Override
  public Optional<AuthUser> findByEmail(String email) {
    List<UserRepresentation> users = keycloak.realm(realm).users().searchByEmail(email, true);
    return getAuthUser(users);
  }

  @NotNull
  private Optional<AuthUser> getAuthUser(List<UserRepresentation> users) {
    if (!users.isEmpty()) {
      var user = users.getFirst();
      return Optional.of(this.mapUser(user));
    } else {
      return Optional.empty();
    }
  }

  @Override
  public Optional<AuthUser> findByUsername(String username) {
    List<UserRepresentation> users = keycloak.realm(realm).users().searchByUsername(username, true);
    return getAuthUser(users);
  }

  /**
   * Example Usage: Optional<AuthUser> user =
   * identityProvider.findByCustomAttribute("username=inspark");
   */
  @Override
  public List<AuthUser> findByCustomAttribute(String query) {
    List<UserRepresentation> users = keycloak.realm(realm).users().searchByAttributes(query);
    List<AuthUser> authUsers = new ArrayList<>();
    for (UserRepresentation user : users) {
      AuthUser mappedUser = mapUser(user);
      authUsers.add(mappedUser);
    }
    return authUsers;
  }

  /**
   * This method requires the role <b>view-realm</b> to be enabled for the client service accounts
   * roles in keycloak
   */
  @Override
  public List<AuthUser> findByRole(Role role) {
    List<UserRepresentation> users =
        keycloak.realm(realm).roles().get(role.name()).getUserMembers();
    List<AuthUser> authUsers = new ArrayList<>();
    for (UserRepresentation user : users) {
      AuthUser mappedUser = mapUser(user);
      authUsers.add(mappedUser);
    }
    return authUsers;
  }

  @Override
  public void deleteById(String id) {
    log.info("Deleting user with id: {}", id);
    try {
      keycloak.realm(realm).users().delete(id);
      log.info("User with id: {} deleted successfully", id);
    } catch (WebApplicationException e) {
      log.error("Error deleting user with id: {}", id, e);
      throw new NotFoundException(NotFoundException.NotFoundExceptionType.USER_NOT_FOUND);
    }
  }

  @Override
  public AuthUser create(AuthUser authUser) {
    log.info("Creating user with email: {}", authUser.getEmail());
    try {
      UserRepresentation userRepresentation = authMapper.toUserRepresentation(authUser);
      userRepresentation.setEnabled(true);
      userRepresentation.setEmailVerified(true);
      Response response = keycloak.realm(realm).users().create(userRepresentation);
      String userId = CreatedResponseUtil.getCreatedId(response);
      userRepresentation = keycloak.realm(realm).users().get(userId).toRepresentation();
      if (authUser.getRoles() != null) {
        for (Role roleName : authUser.getRoles()) {
          RoleRepresentation role =
              keycloak.realm(realm).roles().get(String.valueOf(roleName)).toRepresentation();
          keycloak
              .realm(realm)
              .users()
              .get(userId)
              .roles()
              .realmLevel()
              .add(Collections.singletonList(role));
        }
      }
      // Add required action to set password
      keycloak
          .realm(realm)
          .users()
          .get(userId)
          .executeActionsEmail(Collections.singletonList("UPDATE_PASSWORD"));

      log.info("User with email: {} created successfully", authUser.getEmail());
      var createdUser = authMapper.toAuthUser(userRepresentation);
      createdUser.setRoles(authUser.getRoles());
      return createdUser;
    } catch (WebApplicationException e) {
      log.error("Error creating user with email: {}", authUser.getEmail(), e);
      throw new ExistsException(ExistsException.ExistsExceptionType.USER_ALREADY_EXISTS);
    }
  }

  @Override
  public AuthUser update(AuthUser user) {
    UserRepresentation userRepresentation = authMapper.toUserRepresentation(user);
    userRepresentation.singleAttribute("locale", user.getLocale().name());
    userRepresentation.singleAttribute("phoneNumber", user.getPhoneNumber());
    userRepresentation.singleAttribute("profilePicture", user.getProfilePicture());
    keycloak.realm(realm).users().get(user.getId()).update(userRepresentation);

    return this.findById(user.getId())
        .orElseThrow(
            () -> new NotFoundException(NotFoundException.NotFoundExceptionType.USER_NOT_FOUND));
  }

  @Override
  public AuthUser enableUser(String userId) {
    UserRepresentation userRepresentation =
        keycloak.realm(realm).users().get(userId).toRepresentation();
    userRepresentation.setEnabled(true);
    keycloak.realm(realm).users().get(userRepresentation.getId()).update(userRepresentation);
    UserRepresentation userRepresentationUpdated =
        keycloak.realm(realm).users().get(userRepresentation.getId()).toRepresentation();
    return authMapper.toAuthUser(userRepresentationUpdated);
  }

  @Override
  public AuthUser disableUser(String userId) {
    UserRepresentation userRepresentation =
        keycloak.realm(realm).users().get(userId).toRepresentation();
    userRepresentation.setEnabled(false);
    keycloak.realm(realm).users().get(userRepresentation.getId()).update(userRepresentation);
    UserRepresentation userRepresentationUpdated =
        keycloak.realm(realm).users().get(userRepresentation.getId()).toRepresentation();
    return authMapper.toAuthUser(userRepresentationUpdated);
  }

  private List<Role> getUserRoles(String userId) {
    List<RoleRepresentation> realmRoles =
        keycloak.realm(realm).users().get(userId).roles().realmLevel().listEffective();
    return realmRoles.stream()
        .map(RoleRepresentation::getName)
        .filter(roleName -> Arrays.asList("admin", "user").contains(roleName))
        .map(Role::valueOf)
        .toList();
  }

  private AuthUser mapUser(UserRepresentation userRepresentation) {
    List<Role> roles = getUserRoles(userRepresentation.getId());
    AuthUser authUser = authMapper.toAuthUser(userRepresentation);
    String locale =
        userRepresentation.getAttributes().getOrDefault("locale", List.of(DEFAULT_LOCALE)).stream()
            .findFirst()
            .orElse(null);
    authUser.setLocale(Locale.valueOf(locale));
    authUser.setPhoneNumber(
        userRepresentation.getAttributes().getOrDefault("phoneNumber", List.of()).stream()
            .findFirst()
            .orElse(null));
    authUser.setProfilePicture(
        userRepresentation.getAttributes().getOrDefault("profilePicture", List.of()).stream()
            .findFirst()
            .orElse(null));

    authUser.setRoles(roles);
    return authUser;
  }
}
