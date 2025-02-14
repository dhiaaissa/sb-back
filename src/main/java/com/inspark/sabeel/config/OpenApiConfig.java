package com.inspark.sabeel.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeIn;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import io.swagger.v3.oas.annotations.security.*;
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
      @Server(description = "Local ENV", url = "http://localhost:8081"),
      @Server(description = "Production ENV", url = "https://api.sabeel.org")
    },
    security = {@SecurityRequirement(name = "keycloak")})
@SecurityScheme(
    name = "keycloak",
    type = SecuritySchemeType.OAUTH2,
    scheme = "bearer",
    bearerFormat = "JWT",
    in = SecuritySchemeIn.HEADER,
    flows =
        @OAuthFlows(
            authorizationCode =
                @OAuthFlow(
                    authorizationUrl =
                        "http://localhost:8082/realms/Sabeel/protocol/openid-connect/auth",
                    tokenUrl = "http://localhost:8082/realms/Sabeel/protocol/openid-connect/token",
                    scopes = {
                      @OAuthScope(name = "openid", description = "OpenID Connect scope"),
                      @OAuthScope(name = "profile", description = "Profile access")
                    })))
public class OpenApiConfig {}
// @SecurityScheme(
//        name = "keycloak",
//        type = SecuritySchemeType.OAUTH2,
//        scheme = "bearer",
//        bearerFormat = "JWT",
//        in = SecuritySchemeIn.HEADER,
//        flows =
//        @OAuthFlows(
//                implicit =
//                @OAuthFlow(
//                        authorizationUrl =
//
// "http://localhost:8082/realms/Sabeel/protocol/openid-connect/auth",
//                        scopes = {
//                                @OAuthScope(name = "openid", description = "OpenID Connect
// scope"),
//                                @OAuthScope(name = "profile", description = "Profile access")
//                        })))
