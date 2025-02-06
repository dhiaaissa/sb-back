package com.inspark.sabeel.config;

import static org.keycloak.OAuth2Constants.CLIENT_CREDENTIALS;

import java.util.HashMap;
import java.util.Map;
import org.keycloak.admin.client.KeycloakBuilder;
import org.keycloak.admin.client.resource.RealmResource;
import org.keycloak.authorization.client.AuthzClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KeycloakConfig {

  @Value("${keycloak.auth-server-url}")
  public String serverUrl;

  @Value("${keycloak.realm}")
  public String realm;

  @Value("${keycloak.resource}")
  public String clientId;

  @Value("${keycloak.credentials.secret}")
  public String clientSecret;

  /* !This bean creates a RealmResource object. The RealmResource object is a representation of a realm in Keycloak.
  It provides methods that allow you to interact with the Keycloak server, such as creating and managing users,
  clients, and roles within the realm. */
  @Bean
  public RealmResource keycloak() {
    return KeycloakBuilder.builder()
        .grantType(CLIENT_CREDENTIALS)
        .serverUrl(serverUrl)
        .realm(realm)
        .clientId(clientId)
        .clientSecret(clientSecret)
        .build()
        .realm(realm);
  }

  // This bean creates an AuthzClient object. The AuthzClient object is used to interact with
  // Keycloak's
  // authorization services. It provides methods for obtaining permissions and evaluating access
  // policies.
  @Bean
  public AuthzClient authzClient() {
    Map<String, Object> clientCredentials = new HashMap<>();
    clientCredentials.put("secret", clientSecret);
    clientCredentials.put("provider", "secret");

    org.keycloak.authorization.client.Configuration configuration =
        new org.keycloak.authorization.client.Configuration(
            serverUrl, realm, clientId, clientCredentials, null);
    return AuthzClient.create(configuration);
  }
}
