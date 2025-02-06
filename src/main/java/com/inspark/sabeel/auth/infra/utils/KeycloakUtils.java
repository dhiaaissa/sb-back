package com.inspark.sabeel.auth.infra.utils;

import org.keycloak.representations.idm.CredentialRepresentation;

public class KeycloakUtils {

  private KeycloakUtils() {}

  public static CredentialRepresentation createPasswordCredentials(String password) {
    CredentialRepresentation passwordCredentials = new CredentialRepresentation();
    passwordCredentials.setTemporary(false);
    passwordCredentials.setType(CredentialRepresentation.PASSWORD);
    passwordCredentials.setValue(password);
    return passwordCredentials;
  }
}
