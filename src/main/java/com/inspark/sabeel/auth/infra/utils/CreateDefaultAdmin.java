package com.inspark.sabeel.auth.infra.utils;

import com.inspark.sabeel.auth.domain.enums.Locale;
import com.inspark.sabeel.auth.domain.enums.Role;
import com.inspark.sabeel.users.infrastructure.entity.AdminEntity;
import com.inspark.sabeel.users.infrastructure.repository.AdminRepository;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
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

@RequiredArgsConstructor
@Service
@Log4j2
public class CreateDefaultAdmin {
  @Value("${keycloak.realm}")
  public String realm;

  @Bean
  @Transactional
  public CommandLineRunner run(Keycloak keycloak, AdminRepository adminRepository) {

    return args -> {
      log.info("Creating default admin user");

      Locale locale = Locale.ar;
      String phoneNumber = "54750526";
      String email = "admin@sabeel.com";
      String firstName = "Admin";
      String lastName = "Admin";

      if (!keycloak.realm(realm).users().searchByEmail(email, true).isEmpty()) {
        log.info("Admin user already exists");
        return;
      }

      try {
        UserRepresentation userRepresentation = new UserRepresentation();
        userRepresentation.setEmail(email);
        userRepresentation.setFirstName(firstName);
        userRepresentation.setLastName(lastName);
        userRepresentation.setEnabled(true);
        userRepresentation.setEmailVerified(true);
        userRepresentation.setAttributes(
            Map.of("phoneNumber", List.of(phoneNumber), "locale", List.of(locale.name())));
        userRepresentation.setRequiredActions(Collections.singletonList("UPDATE_PASSWORD"));
        userRepresentation.setGroups(Collections.singletonList("admins"));
        CredentialRepresentation credentialRepresentation =
            KeycloakUtils.createPasswordCredentials("2cO9cpWytVHgp9x", false);

        userRepresentation.setCredentials(Collections.singletonList(credentialRepresentation));
        Response response = keycloak.realm(realm).users().create(userRepresentation);
        String userId = CreatedResponseUtil.getCreatedId(response);

        RoleRepresentation superAdmin =
            keycloak.realm(realm).roles().get(String.valueOf(Role.super_admin)).toRepresentation();
        RoleRepresentation admin =
            keycloak.realm(realm).roles().get(String.valueOf(Role.admin)).toRepresentation();

        RoleRepresentation user =
            keycloak.realm(realm).roles().get(String.valueOf(Role.user)).toRepresentation();

        List<RoleRepresentation> roles = List.of(superAdmin, admin, user);

        keycloak.realm(realm).users().get(userId).roles().realmLevel().add(roles);

        AdminEntity deafultAdmin =
            AdminEntity.builder()
                .id(UUID.fromString(userId))
                .email(email)
                .firstName(firstName)
                .lastName(lastName)
                .locale(locale)
                .phoneNumber(phoneNumber)
                .build();
        adminRepository.save(deafultAdmin);
      } catch (WebApplicationException e) {
        log.error("Error creating default admin user", e);
      }
    };
  }
}
