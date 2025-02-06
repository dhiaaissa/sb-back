package com.inspark.sabeel.auth.infra.adapter;

import com.inspark.sabeel.auth.domain.enums.Role;
import com.inspark.sabeel.auth.domain.model.AccessToken;
import com.inspark.sabeel.auth.domain.model.AuthUser;
import com.inspark.sabeel.auth.domain.port.output.Authorizations;
import com.inspark.sabeel.auth.infra.mapper.AuthMapper;
import com.inspark.sabeel.auth.infra.utils.KeycloakUtils;
import com.inspark.sabeel.exception.AuthorizationException;
import com.inspark.sabeel.exception.ExistsException;
import com.inspark.sabeel.exception.NotFoundException;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;
import java.util.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.keycloak.admin.client.CreatedResponseUtil;
import org.keycloak.admin.client.resource.RealmResource;
import org.keycloak.admin.client.resource.UserResource;
import org.keycloak.authorization.client.AuthzClient;
import org.keycloak.representations.AccessTokenResponse;
import org.keycloak.representations.idm.CredentialRepresentation;
import org.keycloak.representations.idm.RoleRepresentation;
import org.keycloak.representations.idm.UserRepresentation;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

/** Adapter for Keycloak authorization operations. */
@Component
@RequiredArgsConstructor
@Slf4j
public class AuthorizationsKeycloakAdapter implements Authorizations {

  private final AuthzClient authzClient;
  private final RealmResource mKeycloak;
  private final AuthMapper authMapper;

  @Value("${keycloak.auth-server-url}")
  public String serverUrl;

  @Value("${keycloak.realm}")
  public String realm;

  @Value("${keycloak.resource}")
  public String clientId;

  @Value("${keycloak.credentials.secret}")
  public String clientSecret;

  @Override
  public AccessToken signIn(String email, String password) {
    log.info("Attempting to sign in the user with email: {}", email);
    if (!isUserEnabled(email)) {
      log.error("User with email: {} is disabled", email);
      throw new AuthorizationException(
          AuthorizationException.AuthorizationExceptionType.ACCOUNT_DISABLED);
    }
    try {
      AccessTokenResponse accessTokenResponse = authzClient.obtainAccessToken(email, password);
      log.info("User with email: {} signed in successfully", email);
      return authMapper.toToken(accessTokenResponse);
    } catch (Exception e) {
      log.error("Error while signing in user with email: {}", email);
      throw new AuthorizationException(
          AuthorizationException.AuthorizationExceptionType.INVALID_CREDENTIALS);
    }
  }

  private boolean isUserEnabled(String email) {
    // Use Keycloak Admin API to check if user is enabled
    AuthUser user =
        this.getByEmail(email)
            .orElseThrow(
                () ->
                    new NotFoundException(NotFoundException.NotFoundExceptionType.USER_NOT_FOUND));
    return user.isEnabled();
  }

  @Override
  public AuthUser signUp(AuthUser authUser) {
    log.info("Attempting to sign up the user with email: {}", authUser.getEmail());
    UserRepresentation userRepresentation = authMapper.toUserRepresentation(authUser);
    userRepresentation.setEnabled(true);

    CredentialRepresentation credentialRepresentation =
        KeycloakUtils.createPasswordCredentials(authUser.getPassword());
    userRepresentation.setCredentials(Collections.singletonList(credentialRepresentation));

    try {
      Response response = mKeycloak.users().create(userRepresentation);
      String userId = CreatedResponseUtil.getCreatedId(response);
      authUser.setId(userId);
      if (authUser.getRoles() != null) {
        for (Role roleName : authUser.getRoles()) {
          RoleRepresentation role =
              mKeycloak.roles().get(String.valueOf(roleName)).toRepresentation();
          mKeycloak.users().get(userId).roles().realmLevel().add(Collections.singletonList(role));
        }
      }
      log.info("User with email: {} signed up successfully", authUser.getEmail());
    } catch (WebApplicationException e) {
      log.error("Error creating user with email: {}", authUser.getEmail(), e);
      throw new ExistsException(ExistsException.ExistsExceptionType.USER_ALREADY_EXISTS);
    }
    return authUser;
  }

  @Override
  public AccessToken refreshToken(String refreshToken)
      throws AuthorizationException, NotFoundException {
    log.info("Refreshing token with refresh token: {}", refreshToken);
    RestTemplate restTemplate = new RestTemplate();
    HttpHeaders headers = new HttpHeaders();
    headers.add("Content-Type", "application/x-www-form-urlencoded");
    MultiValueMap<String, String> map = new LinkedMultiValueMap<>();
    map.add("client_id", clientId);
    map.add("client_secret", clientSecret);
    map.add("refresh_token", refreshToken);
    map.add("grant_type", "refresh_token");
    HttpEntity<MultiValueMap<String, String>> request = new HttpEntity<>(map, headers);
    String url = serverUrl + "/realms/" + realm + "/protocol/openid-connect/token";
    try {
      ResponseEntity<AccessToken> response =
          restTemplate.exchange(url, HttpMethod.POST, request, AccessToken.class);
      log.info("Token refreshed successfully with refresh token: {}", refreshToken);
      return response.getBody();
    } catch (HttpClientErrorException e) {
      log.error("Error refreshing token with refresh token: {}", refreshToken, e);
      if (e.getStatusCode() == HttpStatus.BAD_REQUEST) {
        throw new AuthorizationException(
            AuthorizationException.AuthorizationExceptionType.USER_TEMPORARY_TOKEN_INVALID);
      } else {
        throw e;
      }
    }
  }

  @Override
  public Optional<AuthUser> getById(String id) {
    log.info("Getting user with id: {}", id);
    UserRepresentation userRepresentation = mKeycloak.users().get(id).toRepresentation();
    if (userRepresentation == null) {
      log.info("User with id: {} not found", id);
      return Optional.empty();
    }
    List<Role> roles = getUserRoles(id);
    AuthUser authUser = authMapper.toAuthUser(userRepresentation);
    authUser.setRoles(roles);
    log.info("User with id: {} retrieved successfully", id);
    return Optional.of(authUser);
  }

  @Override
  public List<AuthUser> getAll(List<String> roles) {
    log.info("Getting all users with roles: {}", roles);
    List<UserRepresentation> users = mKeycloak.users().list();
    List<AuthUser> authUsers = new ArrayList<>();
    for (UserRepresentation user : users) {
      List<RoleRepresentation> userRoles =
          mKeycloak.users().get(user.getId()).roles().realmLevel().listAll();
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
    log.info("Retrieved {} users with specified roles", authUsers.size());
    return authUsers;
  }

  @Override
  public Optional<AuthUser> getByEmail(String email) {
    log.info("Getting user with email: {}", email);
    List<UserRepresentation> users = mKeycloak.users().searchByEmail(email, true);

    if (!users.isEmpty()) {
      log.info("User with email: {} found", email);
      var user = users.getFirst();
      List<Role> roles = getUserRoles(user.getId());
      AuthUser authUser = authMapper.toAuthUser(user);
      authUser.setRoles(roles);

      return Optional.of(authUser);
    } else {
      log.info("User with email: {} not found", email);
      return Optional.empty();
    }
  }

  @Override
  public void delete(String id) {
    log.info("Deleting user with id: {}", id);
    try {
      mKeycloak.users().delete(id);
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
      Response response = mKeycloak.users().create(userRepresentation);
      String userId = CreatedResponseUtil.getCreatedId(response);
      userRepresentation = mKeycloak.users().get(userId).toRepresentation();
      if (authUser.getRoles() != null) {
        for (Role roleName : authUser.getRoles()) {
          RoleRepresentation role =
              mKeycloak.roles().get(String.valueOf(roleName)).toRepresentation();
          mKeycloak.users().get(userId).roles().realmLevel().add(Collections.singletonList(role));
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
    log.info("Updating user with id: {}", user.getId());
    UserRepresentation userRepresentation = authMapper.toUserRepresentation(user);
    mKeycloak.users().get(user.getId()).update(userRepresentation);

    if (user.getRoles() != null && !user.getRoles().isEmpty()) {
      UserResource userResource = mKeycloak.users().get(user.getId());
      userResource.roles().realmLevel().listEffective().stream()
          .filter(role -> !role.getName().equals("default-roles-inspark-forge"))
          .forEach(role -> userResource.roles().realmLevel().remove(List.of(role)));
      for (Role roleName : user.getRoles()) {
        RoleRepresentation role =
            mKeycloak.roles().get(String.valueOf(roleName)).toRepresentation();
        userResource.roles().realmLevel().add(Collections.singletonList(role));
      }
    }

    UserRepresentation userRepresentationUpdated =
        mKeycloak.users().get(user.getId()).toRepresentation();
    log.info("User with id: {} updated successfully", user.getId());
    return authMapper.toAuthUser(userRepresentationUpdated);
  }

  @Override
  public AuthUser resetPassword(String email, String password) {
    log.info("Resetting password for user with email: {}", email);
    UserRepresentation userRepresentation = mKeycloak.users().searchByEmail(email, true).get(0);
    CredentialRepresentation credentialRepresentation =
        KeycloakUtils.createPasswordCredentials(password);
    mKeycloak.users().get(userRepresentation.getId()).resetPassword(credentialRepresentation);
    UserRepresentation userRepresentationUpdated =
        mKeycloak.users().get(userRepresentation.getId()).toRepresentation();
    log.info("Password reset successfully for user with email: {}", email);
    return authMapper.toAuthUser(userRepresentationUpdated);
  }

  @Override
  public AuthUser changePassword(String userId, String currentPassword, String newPassword) {
    log.info("Changing password for user with id: {}", userId);
    UserRepresentation userRepresentation = mKeycloak.users().get(userId).toRepresentation();
    try {
      authzClient.obtainAccessToken(userRepresentation.getEmail(), currentPassword);
    } catch (Exception e) {
      log.error("Error changing password for user with id: {}", userId, e);
      throw new AuthorizationException(
          AuthorizationException.AuthorizationExceptionType.CURRENT_PASSWORD_INVALID);
    }
    CredentialRepresentation credentialRepresentation =
        KeycloakUtils.createPasswordCredentials(newPassword);
    mKeycloak.users().get(userRepresentation.getId()).resetPassword(credentialRepresentation);

    UserRepresentation userRepresentationUpdated =
        mKeycloak.users().get(userRepresentation.getId()).toRepresentation();
    log.info("Password changed successfully for user with id: {}", userId);
    return authMapper.toAuthUser(userRepresentationUpdated);
  }

  @Override
  public AuthUser activateAccount(String email) {
    log.info("Activating account for user with email: {}", email);
    UserRepresentation userRepresentation = mKeycloak.users().searchByEmail(email, true).getFirst();
    userRepresentation.setEmailVerified(true);
    mKeycloak.users().get(userRepresentation.getId()).update(userRepresentation);
    UserRepresentation userRepresentationUpdated =
        mKeycloak.users().get(userRepresentation.getId()).toRepresentation();
    log.info("Account activated successfully for user with email: {}", email);
    return authMapper.toAuthUser(userRepresentationUpdated);
  }

  @Override
  public AuthUser toggle(String userId) {
    log.info("Toggling status for user with id: {}", userId);
    UserRepresentation userRepresentation = mKeycloak.users().get(userId).toRepresentation();
    userRepresentation.setEnabled(!userRepresentation.isEnabled());
    mKeycloak.users().get(userRepresentation.getId()).update(userRepresentation);
    UserRepresentation userRepresentationUpdated =
        mKeycloak.users().get(userRepresentation.getId()).toRepresentation();
    log.info("Status toggled successfully for user with id: {}", userId);
    return authMapper.toAuthUser(userRepresentationUpdated);
  }

  @Override
  public void logout(String userId) {
    log.info("Logging out user with id: {}", userId);
    mKeycloak.users().get(userId).logout();
    log.info("User with id: {} logged out successfully", userId);
  }

  private List<Role> getUserRoles(String userId) {
    List<RoleRepresentation> realmRoles =
        mKeycloak.users().get(userId).roles().realmLevel().listEffective();
    return realmRoles.stream()
        .map(roleRepresentation -> roleRepresentation.getName().toUpperCase())
        .filter(
            roleName ->
                Arrays.asList(
                        "TALENT",
                        "RH",
                        "RECRUITER",
                        "COMPANY_MANAGER",
                        "ADMIN",
                        "COACH",
                        "SUPER_ADMIN",
                        "EMPLOYEE")
                    .contains(roleName))
        .map(Role::valueOf)
        .toList();
  }
}
