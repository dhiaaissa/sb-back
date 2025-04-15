package com.inspark.sabeel.auth.infra.utils;

import com.inspark.sabeel.auth.domain.enums.Locale;
import com.inspark.sabeel.auth.domain.enums.Role;
import com.inspark.sabeel.partners.domain.enums.PartnerCategory;
import com.inspark.sabeel.partners.domain.enums.PartnerType;
import com.inspark.sabeel.partners.infrastructure.entity.PartnerEntity;
import com.inspark.sabeel.partners.infrastructure.repository.PartnerRepository;
import com.inspark.sabeel.shared.entity.Location;
import com.inspark.sabeel.users.infrastructure.entity.AdminEntity;
import com.inspark.sabeel.users.infrastructure.entity.UserEntity;
import com.inspark.sabeel.users.infrastructure.repository.AdminRepository;
import com.inspark.sabeel.users.infrastructure.repository.UserRepository;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;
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

@Service
@Log4j2
public class CreateDefaultUsers {
    @Value("${keycloak.realm}")
    public String realm;

    @Bean
    @Transactional
    public CommandLineRunner run(
            Keycloak keycloak,
            AdminRepository adminRepository,
            UserRepository userRepository,
            PartnerRepository partnerRepository) {
        return args -> {
            log.info("Creating default admin, user and partner if not exists in Keycloak or Database");
            createDefaultAdmin(keycloak, adminRepository);
            createDefaultUser(keycloak, userRepository);
            createDefaultPartner(keycloak, partnerRepository);
        };
    }

    private void createDefaultAdmin(Keycloak keycloak, AdminRepository adminRepository) {
        Locale locale = Locale.ar;
        String adminPhoneNumber = "54750526";
        String adminEmail = "admin@sabeel.com";
        String adminFirstName = "Admin";
        String adminLastName = "Admin";
        String adminUsername = "admin";

        List<UserRepresentation> keycloakAdminUsers =
                keycloak.realm(realm).users().searchByEmail(adminEmail, true);
        if (!keycloakAdminUsers.isEmpty()) {
            log.info("Admin user found in Keycloak, checking database...");
            AdminEntity existingAdminInDb = adminRepository.findByEmail(adminEmail);
            if (existingAdminInDb != null) {
                log.info("Admin user already exists in Keycloak and Database.");
            } else {
                log.info("Admin user found in Keycloak but not in Database, adding to Database.");
                UserRepresentation adminRepresentation =
                        keycloakAdminUsers.getFirst(); // Assuming first match is the correct one
                AdminEntity defaultAdmin = AdminEntity.builder()
                        .id(UUID.fromString(adminRepresentation.getId()))
                        .email(adminEmail)
                        .username(adminUsername)
                        .firstName(adminFirstName)
                        .lastName(adminLastName)
                        .locale(locale)
                        .phoneNumber(adminPhoneNumber)
                        .build();
                adminRepository.save(defaultAdmin);
                log.info("Admin user added to database from existing Keycloak user.");
            }

        } else {
            log.info("Admin user not found in Keycloak, creating...");
            try {
                UserRepresentation adminRepresentation = new UserRepresentation();
                adminRepresentation.setEmail(adminEmail);
                adminRepresentation.setFirstName(adminFirstName);
                adminRepresentation.setLastName(adminLastName);
                adminRepresentation.setUsername(adminUsername);
                adminRepresentation.setEnabled(true);
                adminRepresentation.setEmailVerified(true);
                adminRepresentation.setAttributes(
                        Map.of("phoneNumber", List.of(adminPhoneNumber), "locale", List.of(locale.name())));
                adminRepresentation.setRequiredActions(Collections.singletonList("UPDATE_PASSWORD"));
                adminRepresentation.setGroups(Collections.singletonList("admins"));
                CredentialRepresentation adminCredentialRepresentation =
                        KeycloakUtils.createPasswordCredentials("Admin123", true);
                adminRepresentation.setCredentials(Collections.singletonList(adminCredentialRepresentation));
                Response adminResponse = keycloak.realm(realm).users().create(adminRepresentation);
                String adminUserId = CreatedResponseUtil.getCreatedId(adminResponse);
                RoleRepresentation superAdmin = keycloak.realm(realm)
                        .roles()
                        .get(String.valueOf(Role.super_admin))
                        .toRepresentation();
                RoleRepresentation adminRole = keycloak.realm(realm)
                        .roles()
                        .get(String.valueOf(Role.admin))
                        .toRepresentation();
                RoleRepresentation userRole = keycloak.realm(realm)
                        .roles()
                        .get(String.valueOf(Role.user))
                        .toRepresentation();
                List<RoleRepresentation> adminRoles = List.of(superAdmin, adminRole, userRole);
                keycloak.realm(realm)
                        .users()
                        .get(adminUserId)
                        .roles()
                        .realmLevel()
                        .add(adminRoles);
                AdminEntity defaultAdmin = AdminEntity.builder()
                        .id(UUID.fromString(adminUserId))
                        .email(adminEmail)
                        .username(adminUsername)
                        .firstName(adminFirstName)
                        .lastName(adminLastName)
                        .locale(locale)
                        .phoneNumber(adminPhoneNumber)
                        .build();
                adminRepository.save(defaultAdmin);
                log.info("Admin user created in Keycloak and Database.");
            } catch (WebApplicationException e) {
                log.error("Error creating default admin user", e);
            }
        }
    }

    private void createDefaultUser(Keycloak keycloak, UserRepository userRepository) {
        Locale locale = Locale.ar;
        String userPhoneNumber = "54750527";
        String userEmail = "user@sabeel.com";
        String userFirstName = "User";
        String userLastName = "User";
        String username = "user";

        List<UserRepresentation> keycloakUsers = keycloak.realm(realm).users().searchByEmail(userEmail, true);
        if (!keycloakUsers.isEmpty()) {
            log.info("User found in Keycloak, checking database...");
            UserEntity existingUserInDb = userRepository.findByEmail(userEmail).orElse(null);
            if (existingUserInDb != null) {
                log.info("User already exists in Keycloak and Database.");
            } else {
                log.info("User found in Keycloak but not in Database, adding to Database.");
                UserRepresentation userRepresentation =
                        keycloakUsers.getFirst(); // Assuming first match is the correct one
                Location location = new Location();
                location.setAddress("Dar Chaabane El Fehri");
                location.setCity("Dar Chaabane");
                location.setState("Nabeul");
                location.setCountry("Tunisia");
                location.setLatitude(36.4700);
                location.setLongitude(10.7173);

                UserEntity defaultUser = UserEntity.builder()
                        .id(UUID.fromString(userRepresentation.getId()))
                        .email(userEmail)
                        .firstName(userFirstName)
                        .username(username)
                        .lastName(userLastName)
                        .locale(locale)
                        .location(location)
                        .villageName("Dar Chaabane")
                        .phoneNumber(userPhoneNumber)
                        .build();
                userRepository.save(defaultUser);
                log.info("User added to database from existing Keycloak user.");
            }
        } else {
            log.info("User not found in Keycloak, creating...");
            try {
                UserRepresentation userRepresentation = new UserRepresentation();
                userRepresentation.setEmail(userEmail);
                userRepresentation.setUsername(username);
                userRepresentation.setFirstName(userFirstName);
                userRepresentation.setLastName(userLastName);
                userRepresentation.setEnabled(true);
                userRepresentation.setEmailVerified(true);
                userRepresentation.setAttributes(
                        Map.of("phoneNumber", List.of(userPhoneNumber), "locale", List.of(locale.name())));

                CredentialRepresentation userCredentialRepresentation =
                        KeycloakUtils.createPasswordCredentials("Password123", false);
                userRepresentation.setCredentials(Collections.singletonList(userCredentialRepresentation));

                Response userResponse = keycloak.realm(realm).users().create(userRepresentation);
                String userId = CreatedResponseUtil.getCreatedId(userResponse);

                // Assign user role (or any other roles as needed)
                RoleRepresentation userRole =
                        keycloak.realm(realm).roles().get("user").toRepresentation();
                List<RoleRepresentation> userRoles = List.of(userRole);
                keycloak.realm(realm).users().get(userId).roles().realmLevel().add(userRoles);

                Location location = new Location();
                location.setAddress("Dar Chaabane El Fehri");
                location.setCity("Dar Chaabane");
                location.setState("Nabeul");
                location.setCountry("Tunisia");
                location.setLatitude(36.4700);
                location.setLongitude(10.7173);

                UserEntity defaultUser = UserEntity.builder()
                        .id(UUID.fromString(userId))
                        .email(userEmail)
                        .firstName(userFirstName)
                        .username(username)
                        .lastName(userLastName)
                        .locale(locale)
                        .location(location)
                        .villageName("Dar Chaabane")
                        .phoneNumber(userPhoneNumber)
                        .build();

                userRepository.save(defaultUser);
                log.info("User created in Keycloak and Database.");
            } catch (WebApplicationException e) {
                log.error("Error creating default user", e);
            }
        }
    }

    private void createDefaultPartner(Keycloak keycloak, PartnerRepository partnerRepository) {
        Locale locale = Locale.ar;
        String contactPhoneNumber = "54750528";
        String contactEmail = "sabeel@contact.tn";
        String contactFirstName = "Sabeel";
        String contactLastName = "Contact";
        String contactUsername = "sabeel";

        List<UserRepresentation> keycloakPartners =
                keycloak.realm(realm).users().searchByEmail(contactEmail, true);
        if (!keycloakPartners.isEmpty()) {
            log.info("Partner found in Keycloak, checking database...");
            PartnerEntity existingPartnerInDb = partnerRepository.findByContactEmail(contactEmail);
            if (existingPartnerInDb != null) {
                log.info("Partner already exists in Keycloak and Database.");
            } else {
                log.info("Partner found in Keycloak but not in Database, adding to Database.");
                UserRepresentation partnerRepresentation =
                        keycloakPartners.getFirst(); // Assuming first match is the correct one
                Location location = new Location();
                location.setAddress("Dar Chaabane El Fehri");
                location.setCity("Dar Chaabane");
                location.setState("Nabeul");
                location.setCountry("Tunisia");
                location.setLatitude(36.4700);
                location.setLongitude(10.7173);

                PartnerEntity partnerEntity = PartnerEntity.builder()
                        .id(UUID.fromString(partnerRepresentation.getId()))
                        .name(contactFirstName)
                        .contactName(contactFirstName + " " + contactLastName)
                        .contactEmail(contactEmail)
                        .contactPhone(contactPhoneNumber)
                        .contactOccupation("CEO")
                        .location(location)
                        .category(PartnerCategory.PUBLIC)
                        .type(PartnerType.EDUCATION)
                        .field("Education")
                        .geographicCoverage("Tunisia")
                        .equalOpportunityPolicy("Equal Opportunity Policy")
                        .plansToHireNextYear("Plans to hire next year")
                        .supportTypes(List.of("Support Type 1", "Support Type 2"))
                        .isUser(true)
                        .build();
                partnerRepository.save(partnerEntity);
                log.info("Partner added to database from existing Keycloak user.");
            }
        } else {
            log.info("Partner not found in Keycloak, creating...");
            try {
                UserRepresentation partnerRepresentation = new UserRepresentation();
                partnerRepresentation.setEmail(contactEmail);
                partnerRepresentation.setUsername(contactUsername);
                partnerRepresentation.setFirstName(contactFirstName);
                partnerRepresentation.setLastName(contactLastName);
                partnerRepresentation.setEnabled(true);
                partnerRepresentation.setEmailVerified(true);
                partnerRepresentation.setAttributes(
                        Map.of("phoneNumber", List.of(contactPhoneNumber), "locale", List.of(locale.name())));

                CredentialRepresentation userCredentialRepresentation =
                        KeycloakUtils.createPasswordCredentials("Sabeel123", false);
                partnerRepresentation.setCredentials(Collections.singletonList(userCredentialRepresentation));

                Response partnerResponse = keycloak.realm(realm).users().create(partnerRepresentation);
                String partnerId = CreatedResponseUtil.getCreatedId(partnerResponse);

                // Assign partner role (or any other roles as needed)
                RoleRepresentation partnerRole =
                        keycloak.realm(realm).roles().get("partner").toRepresentation();
                RoleRepresentation userRole = keycloak.realm(realm)
                        .roles()
                        .get(String.valueOf(Role.user))
                        .toRepresentation();
                List<RoleRepresentation> partnerRoles = List.of(partnerRole, userRole);
                keycloak.realm(realm)
                        .users()
                        .get(partnerId)
                        .roles()
                        .realmLevel()
                        .add(partnerRoles);

                Location location = new Location();
                location.setAddress("Dar Chaabane El Fehri");
                location.setCity("Dar Chaabane");
                location.setState("Nabeul");
                location.setCountry("Tunisia");
                location.setLatitude(36.4700);
                location.setLongitude(10.7173);

                PartnerEntity partnerEntity = PartnerEntity.builder()
                        .id(UUID.fromString(partnerId))
                        .name(contactFirstName)
                        .contactName(contactFirstName + " " + contactLastName)
                        .contactEmail(contactEmail)
                        .contactPhone(contactPhoneNumber)
                        .contactOccupation("CEO")
                        .location(location)
                        .category(PartnerCategory.PUBLIC)
                        .type(PartnerType.EDUCATION)
                        .field("Education")
                        .geographicCoverage("Tunisia")
                        .equalOpportunityPolicy("Equal Opportunity Policy")
                        .plansToHireNextYear("Plans to hire next year")
                        .supportTypes(List.of("Support Type 1", "Support Type 2"))
                        .isUser(true)
                        .build();
                partnerRepository.save(partnerEntity);
                log.info("Partner created in Keycloak and Database.");
            } catch (WebApplicationException e) {
                log.error("Error creating default partner", e);
            }
        }
    }
}
