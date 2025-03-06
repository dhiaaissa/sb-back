package com.inspark.sabeel.config;

import static org.keycloak.OAuth2Constants.CLIENT_CREDENTIALS;

import java.util.HashMap;
import java.util.Map;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.admin.client.KeycloakBuilder;
import org.keycloak.authorization.client.AuthzClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KeycloakConfig {

    @Value("${keycloak.url}")
    public String serverUrl;

    @Value("${keycloak.realm}")
    public String realm;

    @Value("${keycloak.client}")
    public String clientId;

    @Value("${keycloak.credentials.secret}")
    public String clientSecret;

    /**
     * this bean creates a Keycloak object. The Keycloak object is used to interact with Keycloak
     * admin services.
     */
    @Bean
    public Keycloak keycloak() {
        return KeycloakBuilder.builder()
                .grantType(CLIENT_CREDENTIALS)
                .serverUrl(serverUrl)
                .realm(realm)
                .clientId(clientId)
                .clientSecret(clientSecret)
                .build();
    }

    /**
     * this bean creates an AuthzClient object. The AuthzClient object is used to interact with
     * Keycloak authorization services.
     */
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
