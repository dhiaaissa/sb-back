package com.inspark.sabeel.auth.infra.adapter;

import com.inspark.sabeel.auth.domain.enums.Role;
import com.inspark.sabeel.auth.domain.model.AccessToken;
import com.inspark.sabeel.auth.domain.model.AuthUser;
import com.inspark.sabeel.auth.domain.port.output.OIDCAuthentication;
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
import org.keycloak.admin.client.Keycloak;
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
public class KeycloakAuthenticationAdapter implements OIDCAuthentication {

    private final AuthzClient authzClient;
    private final Keycloak keycloak;
    private final AuthMapper authMapper;
    private final KeycloakUserAdapter keycloakUserAdapter;

    @Value("${keycloak.url}")
    public String serverUrl;

    @Value("${keycloak.realm}")
    public String realm;

    @Value("${keycloak.client}")
    public String clientId;

    @Value("${keycloak.credentials.secret}")
    public String clientSecret;

    @Override
    public AccessToken signIn(String email, String password) {
        log.info("Attempting to sign in the user with email: {}", email);
        AuthUser user = this.keycloakUserAdapter
                .findByEmail(email)
                .orElseThrow(() -> new NotFoundException(NotFoundException.NotFoundExceptionType.USER_NOT_FOUND));
        if (Boolean.FALSE.equals(user.getEnabled())) {
            log.error("User with email: {} is disabled", email);
            throw new AuthorizationException(AuthorizationException.AuthorizationExceptionType.ACCOUNT_DISABLED);
        }
        try {
            AccessTokenResponse accessTokenResponse = authzClient.obtainAccessToken(email, password);
            log.info("User with email: {} signed in successfully", email);
            return authMapper.toToken(accessTokenResponse);
        } catch (Exception e) {
            log.error("Error while signing in user with email: {}", email);
            throw new AuthorizationException(AuthorizationException.AuthorizationExceptionType.INVALID_CREDENTIALS);
        }
    }

    @Override
    public void signUp(AuthUser authUser) {
        log.info("Attempting to sign up the user with email: {}", authUser.getEmail());
        UserRepresentation userRepresentation = authMapper.toUserRepresentation(authUser);
        userRepresentation.setEnabled(true);

        CredentialRepresentation credentialRepresentation =
                KeycloakUtils.createPasswordCredentials(authUser.getPassword(), false);
        userRepresentation.setCredentials(Collections.singletonList(credentialRepresentation));

        try {
            Response response = keycloak.realm(realm).users().create(userRepresentation);
            String userId = CreatedResponseUtil.getCreatedId(response);
            authUser.setId(userId);
            if (authUser.getRoles() != null) {
                for (Role roleName : authUser.getRoles()) {
                    RoleRepresentation role = keycloak.realm(realm)
                            .roles()
                            .get(String.valueOf(roleName))
                            .toRepresentation();
                    keycloak.realm(realm)
                            .users()
                            .get(userId)
                            .roles()
                            .realmLevel()
                            .add(Collections.singletonList(role));
                }
            }
            log.info("User with email: {} signed up successfully", authUser.getEmail());
        } catch (WebApplicationException e) {
            log.error("Error creating user with email: {}", authUser.getEmail(), e);
            throw new ExistsException(ExistsException.ExistsExceptionType.USER_ALREADY_EXISTS);
        }
    }

    @Override
    public AccessToken refreshToken(String refreshToken) throws AuthorizationException, NotFoundException {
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
    public AuthUser resetPassword(String email, String password) {
        log.info("Resetting password for user with email: {}", email);
        UserRepresentation userRepresentation =
                keycloak.realm(realm).users().searchByEmail(email, true).getFirst();
        CredentialRepresentation credentialRepresentation = KeycloakUtils.createPasswordCredentials(password, false);
        keycloak.realm(realm).users().get(userRepresentation.getId()).resetPassword(credentialRepresentation);
        UserRepresentation userRepresentationUpdated =
                keycloak.realm(realm).users().get(userRepresentation.getId()).toRepresentation();
        log.info("Password reset successfully for user with email: {}", email);
        return authMapper.toAuthUser(userRepresentationUpdated);
    }

    @Override
    public void sendResetPasswordEmail(String userId) {
        log.info("Sending reset password email for user with id: {}", userId);
        keycloak.realm(realm).users().get(userId).executeActionsEmail(Collections.singletonList("UPDATE_PASSWORD"));
        log.info("Reset password email sent successfully for user with id: {}", userId);
    }

    @Override
    public void sendVerificationEmail(String userId) {
        log.info("Sending verification email for user with id: {}", userId);
        keycloak.realm(realm).users().get(userId).executeActionsEmail(Collections.singletonList("VERIFY_EMAIL"));
        log.info("Verification email sent successfully for user with id: {}", userId);
    }

    @Override
    public AuthUser changePassword(String userId, String currentPassword, String newPassword) {
        log.info("Changing password for user with id: {}", userId);
        UserRepresentation userRepresentation =
                keycloak.realm(realm).users().get(userId).toRepresentation();
        try {
            authzClient.obtainAccessToken(userRepresentation.getEmail(), currentPassword);
        } catch (Exception e) {
            log.error("Error changing password for user with id: {}", userId, e);
            throw new AuthorizationException(
                    AuthorizationException.AuthorizationExceptionType.CURRENT_PASSWORD_INVALID);
        }
        CredentialRepresentation credentialRepresentation = KeycloakUtils.createPasswordCredentials(newPassword, false);
        keycloak.realm(realm).users().get(userRepresentation.getId()).resetPassword(credentialRepresentation);

        UserRepresentation userRepresentationUpdated =
                keycloak.realm(realm).users().get(userRepresentation.getId()).toRepresentation();
        log.info("Password changed successfully for user with id: {}", userId);
        return authMapper.toAuthUser(userRepresentationUpdated);
    }

    @Override
    public AuthUser activateAccount(String email) {
        log.info("Activating account for user with email: {}", email);
        UserRepresentation userRepresentation =
                keycloak.realm(realm).users().searchByEmail(email, true).getFirst();
        userRepresentation.setEmailVerified(true);
        keycloak.realm(realm).users().get(userRepresentation.getId()).update(userRepresentation);
        UserRepresentation userRepresentationUpdated =
                keycloak.realm(realm).users().get(userRepresentation.getId()).toRepresentation();
        log.info("Account activated successfully for user with email: {}", email);
        return authMapper.toAuthUser(userRepresentationUpdated);
    }

    @Override
    public void logout(String userId) {
        log.info("Logging out user with id: {}", userId);
        keycloak.realm(realm).users().get(userId).logout();
        log.info("User with id: {} logged out successfully", userId);
    }
}
