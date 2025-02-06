package com.inspark.sabeel.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeIn;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import io.swagger.v3.oas.annotations.security.OAuthFlow;
import io.swagger.v3.oas.annotations.security.OAuthFlows;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.annotations.servers.Server;

@OpenAPIDefinition(
    info =
        @Info(
            contact = @Contact(name = "Oussema sahbeni", email = "oussemas@inspark.tn"),
            description = "OpenApi documentation for One Saha project",
            title = "OpenApi specification",
            version = "1.0",
            license = @License(name = "Licence name", url = "https://some-url.com"),
            termsOfService = "Terms of service"),
    servers = {
      @Server(description = "Local ENV", url = "http://localhost:8081/api/v1"),
      @Server(description = "Production ENV", url = "https://api.sabeel.org/api/v1")
    },
    security = {@SecurityRequirement(name = "bearerAuth")})
@SecurityScheme(
    name = "keycloak",
    type = SecuritySchemeType.OAUTH2,
    bearerFormat = "JWT",
    scheme = "bearer",
    in = SecuritySchemeIn.HEADER,
    flows =
        @OAuthFlows(
            password =
                @OAuthFlow(
                    authorizationUrl =
                        "http://localhost:8082/realms/Sabeel/protocol/openid-connect/auth",
                    tokenUrl =
                        "http://localhost:8082/realms/Sabeel/protocol/openid-connect/token")))
public class OpenApiConfig {}
