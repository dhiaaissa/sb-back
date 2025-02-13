package com.inspark.sabeel.auth.infra.adapter;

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
import org.keycloak.admin.client.resource.UserResource;
import org.keycloak.representations.idm.RoleRepresentation;
import org.keycloak.representations.idm.UserRepresentation;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class KeycloakUserAdapter implements IdentityProvider {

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
    List<Role> roles = getUserRoles(id);
    AuthUser authUser = authMapper.toAuthUser(userRepresentation);
    authUser.setRoles(roles);
    return Optional.of(authUser);
  }

  @Override
  public List<AuthUser> findAll(List<String> roles) {
    List<UserRepresentation> users = keycloak.realm(realm).users().list();
    List<AuthUser> authUsers = new ArrayList<>();
    for (UserRepresentation user : users) {
      List<RoleRepresentation> userRoles =
          keycloak.realm(realm).users().get(user.getId()).roles().realmLevel().listAll();
      List<Role> roleEnums =
          userRoles.stream()
              .map(role -> Role.fromString(role.getName()))
              .filter(Optional::isPresent)
              .map(Optional::get)
              .toList();

      if (!roles.isEmpty()
          && (roleEnums.stream().anyMatch(role -> roles.contains(role.toString())))) {
        AuthUser authUser = authMapper.toAuthUser(user);
        authUser.setRoles(roleEnums);
        authUsers.add(authUser);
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
      List<Role> roles = getUserRoles(user.getId());
      AuthUser authUser = authMapper.toAuthUser(user);
      authUser.setRoles(roles);
      return Optional.of(authUser);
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
      List<Role> roles = getUserRoles(user.getId());
      AuthUser authUser = authMapper.toAuthUser(user);
      authUser.setRoles(roles);
      authUsers.add(authUser);
    }
    return authUsers;
  }

  @Override
  public List<AuthUser> findByRole(Role role) {
    List<UserRepresentation> users =
        keycloak.realm(realm).roles().get(role.name()).getUserMembers();
    List<AuthUser> authUsers = new ArrayList<>();
    for (UserRepresentation user : users) {
      List<Role> roles = getUserRoles(user.getId());
      AuthUser authUser = authMapper.toAuthUser(user);
      authUser.setRoles(roles);
      authUsers.add(authUser);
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
    keycloak.realm(realm).users().get(user.getId()).update(userRepresentation);

    if (user.getRoles() != null && !user.getRoles().isEmpty()) {
      UserResource userResource = keycloak.realm(realm).users().get(user.getId());
      userResource.roles().realmLevel().listEffective().stream()
          .filter(role -> !role.getName().equals("default-roles-inspark-forge"))
          .forEach(role -> userResource.roles().realmLevel().remove(List.of(role)));
      for (Role roleName : user.getRoles()) {
        RoleRepresentation role =
            keycloak.realm(realm).roles().get(String.valueOf(roleName)).toRepresentation();
        userResource.roles().realmLevel().add(Collections.singletonList(role));
      }
    }

    UserRepresentation userRepresentationUpdated =
        keycloak.realm(realm).users().get(user.getId()).toRepresentation();
    return authMapper.toAuthUser(userRepresentationUpdated);
  }

  @Override
  public AuthUser toggle(String userId) {
    UserRepresentation userRepresentation =
        keycloak.realm(realm).users().get(userId).toRepresentation();
    userRepresentation.setEnabled(!userRepresentation.isEnabled());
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
}
