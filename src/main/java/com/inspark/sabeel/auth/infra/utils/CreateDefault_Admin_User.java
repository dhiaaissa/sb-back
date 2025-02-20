package com.inspark.sabeel.auth.infra.utils;

import com.inspark.sabeel.auth.domain.enums.Locale;
import com.inspark.sabeel.auth.domain.enums.Role;
import com.inspark.sabeel.users.infrastructure.entity.AdminEntity;
import com.inspark.sabeel.users.infrastructure.entity.UserEntity;
import com.inspark.sabeel.users.infrastructure.repository.AdminRepository;
import com.inspark.sabeel.users.infrastructure.repository.UserRepository;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;
import lombok.extern.log4j.Log4j2;
import org.keycloak.admin.client.CreatedResponseUtil;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.representations.idm.CredentialRepresentation;
import org.keycloak.representations.idm.RoleRepresentation;
import org.keycloak.representations.idm.UserRepresentation;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
@Log4j2
public class CreateDefault_Admin_User {
    @Value("${keycloak.realm}")
    public String realm;

    @Bean
    @Transactional
    public CommandLineRunner run(Keycloak keycloak, AdminRepository adminRepository, UserRepository userRepository) {
        return args -> {
            log.info("Creating default admin and user");

            // Create Default Admin
            Locale locale = Locale.ar;
            String adminPhoneNumber = "54750526";
            String adminEmail = "admin@sabeel.com";
            String adminFirstName = "Admin";
            String adminLastName = "Admin";

            if (!keycloak.realm(realm).users().searchByEmail(adminEmail, true).isEmpty()) {
                log.info("Admin user already exists");
            } else {
                try {
                    UserRepresentation adminRepresentation = new UserRepresentation();
                    adminRepresentation.setEmail(adminEmail);
                    adminRepresentation.setFirstName(adminFirstName);
                    adminRepresentation.setLastName(adminLastName);
                    adminRepresentation.setEnabled(true);
                    adminRepresentation.setEmailVerified(true);
                    adminRepresentation.setAttributes(
                            Map.of("phoneNumber", List.of(adminPhoneNumber), "locale", List.of(locale.name())));
                    adminRepresentation.setRequiredActions(Collections.singletonList("UPDATE_PASSWORD"));
                    adminRepresentation.setGroups(Collections.singletonList("admins"));
                    CredentialRepresentation adminCredentialRepresentation =
                            KeycloakUtils.createPasswordCredentials("2cO9cpWytVHgp9x", false);
                    adminRepresentation.setCredentials(Collections.singletonList(adminCredentialRepresentation));
                    Response adminResponse = keycloak.realm(realm).users().create(adminRepresentation);
                    String adminUserId = CreatedResponseUtil.getCreatedId(adminResponse);
                    RoleRepresentation superAdmin =
                            keycloak.realm(realm).roles().get(String.valueOf(Role.super_admin)).toRepresentation();
                    RoleRepresentation adminRole =
                            keycloak.realm(realm).roles().get(String.valueOf(Role.admin)).toRepresentation();
                    RoleRepresentation userRole =
                            keycloak.realm(realm).roles().get(String.valueOf(Role.user)).toRepresentation();
                    List<RoleRepresentation> adminRoles = List.of(superAdmin, adminRole, userRole);
                    keycloak.realm(realm).users().get(adminUserId).roles().realmLevel().add(adminRoles);
                    AdminEntity defaultAdmin =
                            AdminEntity.builder()
                                    .id(UUID.fromString(adminUserId))
                                    .email(adminEmail)
                                    .firstName(adminFirstName)
                                    .lastName(adminLastName)
                                    .locale(locale)
                                    .phoneNumber(adminPhoneNumber)
                                    .build();
                    adminRepository.save(defaultAdmin);
                } catch (WebApplicationException e) {
                    log.error("Error creating default admin user", e);
                }
            }

            // Create Default User
            String userPhoneNumber = "54750527";
            String userEmail = "user@sabeel.com";
            String userFirstName = "User";
            String userLastName = "User";

            if (!keycloak.realm(realm).users().searchByEmail(userEmail, true).isEmpty()) {
                log.info("User already exists");
            } else {
                try {
                    UserRepresentation userRepresentation = new UserRepresentation();
                    userRepresentation.setEmail(userEmail);
                    userRepresentation.setFirstName(userFirstName);
                    userRepresentation.setLastName(userLastName);
                    userRepresentation.setEnabled(true);
                    userRepresentation.setEmailVerified(true);
                    userRepresentation.setAttributes(
                            Map.of("phoneNumber", List.of(userPhoneNumber), "locale", List.of(locale.name())));
                    CredentialRepresentation userCredentialRepresentation =
                            KeycloakUtils.createPasswordCredentials("password123", false);
                    userRepresentation.setCredentials(Collections.singletonList(userCredentialRepresentation));

                    Response userResponse = keycloak.realm(realm).users().create(userRepresentation);
                    String userId = CreatedResponseUtil.getCreatedId(userResponse);

                    // Assign user role (or any other roles as needed)
                    RoleRepresentation userRole =
                            keycloak.realm(realm).roles().get("user").toRepresentation();
                    List<RoleRepresentation> userRoles = List.of(userRole);
                    keycloak.realm(realm).users().get(userId).roles().realmLevel().add(userRoles);

                    UserEntity defaultUser =
                            UserEntity.builder()
                                    .id(UUID.fromString(userId))
                                    .email(userEmail)
                                    .firstName(userFirstName)
                                    .lastName(userLastName)
                                    .locale(locale)
                                    .phoneNumber(userPhoneNumber)
                                    .build();
                    userRepository.save(defaultUser);
                } catch (WebApplicationException e) {
                    log.error("Error creating default user", e);
                }
            }
        };
    }
}