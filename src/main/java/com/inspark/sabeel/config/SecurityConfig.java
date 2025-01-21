package com.inspark.sabeel.config;


import static com.inspark.sabeel.auth.domain.enums.RoleType.ADMIN;
import static com.inspark.sabeel.config.WhiteListConstants.*;

import com.inspark.sabeel.security.JwtFilter;
import com.inspark.sabeel.security.RequestLoggingFilter;
import com.inspark.sabeel.security.oauth2.Oauth2LoginFailureHandler;
import com.inspark.sabeel.security.oauth2.Oauth2LoginSuccessHandler;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationProvider;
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

  private final JwtFilter jwtAuthFilter;
  private final AuthenticationProvider authenticationProvider;
  private final Oauth2LoginSuccessHandler oauth2LoginSuccessHandler;
  private final Oauth2LoginFailureHandler oauth2LoginFailureHandler;
  private final JwtAuthenticationEntrypoint authenticationEntrypoint;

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
        .exceptionHandling(
            exception -> exception.authenticationEntryPoint(authenticationEntrypoint))
        .authorizeHttpRequests(
            request ->
                request
                    .requestMatchers(AUTH_WHITE_LIST)
                    .permitAll()
                    .requestMatchers(HttpMethod.DELETE, DELETE_WHITE_LIST)
                    .hasRole(ADMIN.name())
                    .requestMatchers(HttpMethod.PUT, PUT_WHITE_LIST)
                    .hasRole(ADMIN.name())
                    .requestMatchers(ADMIN_WHITE_LIST)
                    .hasRole(ADMIN.name())
                    .anyRequest()
                    .authenticated()
            //                                        .anyRequest().permitAll()
            ) // Set the authentication provider
        .authenticationProvider(authenticationProvider)
        // Add the JWT filter before the UsernamePasswordAuthenticationFilter
        .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class)
        .addFilterAfter(new RequestLoggingFilter(), UsernamePasswordAuthenticationFilter.class)
        .oauth2Login(
            customizer ->
                customizer
                    .successHandler(oauth2LoginSuccessHandler)
                    .failureHandler(oauth2LoginFailureHandler))
        .build();
  }
}
