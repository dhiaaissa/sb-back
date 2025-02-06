package com.inspark.sabeel.security;

import static com.inspark.sabeel.config.WhiteListConstants.*;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
@EnableMethodSecurity
public class SecurityConfig {

  @Bean
  public SecurityFilterChain jwtAuthorizationSecurityFilterChain(HttpSecurity http)
      throws Exception {
    return http.cors(Customizer.withDefaults())
        .csrf(
            AbstractHttpConfigurer
                ::disable) // we don't need CSRF protection for JWT based authentication
        .sessionManagement(
            session ->
                session.sessionCreationPolicy(
                    SessionCreationPolicy.STATELESS)) // JWT doesn't need sessions
        .authorizeHttpRequests(
            request ->
                request.requestMatchers(AUTH_WHITE_LIST).permitAll().anyRequest().authenticated())
        .oauth2ResourceServer(
            oauth2 ->
                oauth2.jwt(
                    token ->
                        token.jwtAuthenticationConverter(
                            new KeycloakkJwtAuthenticationConverter())))
        .addFilterAfter(new RequestLoggingFilter(), UsernamePasswordAuthenticationFilter.class)
        .build();
  }
}
