package com.inspark.sabeel.security.oauth2;

import static com.inspark.sabeel.auth.domain.enums.RoleType.USER;
import static com.inspark.sabeel.users.domain.enums.NotificationPreference.ALL;

import com.inspark.sabeel.auth.domain.model.AccessToken;
import com.inspark.sabeel.auth.infrastructure.adapter.persistence.SignupService;
import com.inspark.sabeel.auth.infrastructure.adapter.persistence.TokenJpaAdapter;
import com.inspark.sabeel.auth.infrastructure.entity.RoleEntity;
import com.inspark.sabeel.auth.infrastructure.repository.RoleRepository;
import com.inspark.sabeel.users.domain.model.User;
import com.inspark.sabeel.users.infrastructure.entity.UserEntity;
import com.inspark.sabeel.users.infrastructure.mapper.UserMapper;
import com.inspark.sabeel.users.infrastructure.repository.UserRepository;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.oidc.user.DefaultOidcUser;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
@Log4j2
@Service
public class Oauth2LoginSuccessHandler implements AuthenticationSuccessHandler {

  private final SignupService signupService;
  private final UserRepository userRepository;
  private final UserMapper userMapper;
  private final RoleRepository roleRepository;
  private final TokenJpaAdapter tokenJpaAdapter;

  @Value("${application.oauth2.callback-success-url}")
  private String callbackUrl;

  @Override
  @Transactional
  public void onAuthenticationSuccess(
      HttpServletRequest request, HttpServletResponse response, Authentication authentication)
      throws IOException {
    log.info("Authentication: {}", authentication);
    AppUser appUser = getAppUser((OAuth2AuthenticationToken) authentication);
    User user = userMapper.toUser(userRepository.findByEmail(appUser.getEmail()).orElse(null));

    if (user == null) {
      user = createUser(authentication, appUser);
    }
    if (user != null) {
      handleUserAlreadyExists(user, authentication, response);
    }
    // Generate JWT token and refresh token
    Map<String, String> tokenMap = generateToken(user);
    var token = tokenMap.get("token");
    var refreshToken = tokenMap.get("refreshToken");
    // Set the authentication in the context
    SecurityContextHolder.getContext().setAuthentication(authentication);
    String redirectUrl = callbackUrl + "?accessToken=" + token + "&refreshToken=" + refreshToken;
    response.sendRedirect(redirectUrl);
  }

  private void handleUserAlreadyExists(
      User user, Authentication authentication, HttpServletResponse response) {
    OAuth2AuthenticationToken authenticationToken = (OAuth2AuthenticationToken) authentication;
    String provider = authenticationToken.getAuthorizedClientRegistrationId();
    String googleId = user.getProviderId();
    if (!provider.equals(user.getProvider())) {
      user.setProvider(provider);
      user.setProviderId(googleId);
      userRepository.save(userMapper.toUserEntity(user));
    }
  }

  private AppUser getAppUser(OAuth2AuthenticationToken authentication) {
    DefaultOidcUser oidcUser = (DefaultOidcUser) authentication.getPrincipal();
    return AppUser.fromGoogleUser(oidcUser);
  }

  private User createUser(Authentication authentication, AppUser appUser) {
    OAuth2AuthenticationToken authenticationToken = (OAuth2AuthenticationToken) authentication;
    String provider = authenticationToken.getAuthorizedClientRegistrationId();
    String googleId = appUser.getId(); // This is the 'sub' attribute from Google
    RoleEntity userRole = roleRepository.findByName(USER);
    var user =
        UserEntity.builder()
            .id(UUID.randomUUID())
            .provider(provider)
            .providerId(googleId)
            .firstName(appUser.getGivenName())
            .lastName(appUser.getFamilyName())
            .emailVerified(true)
            .enabled(true)
            .notificationPreference(ALL)
            .accountLocked(false)
            .roles(Set.of(userRole))
            .version((short) 0)
            .email(appUser.getEmail())
            .build();
    if (appUser.getImageUrl() != null && !appUser.getImageUrl().isEmpty()) {
      user.setProfilePicture(appUser.getImageUrl());
    }
    var userToSave = userMapper.toUser(user);
    return signupService.signUp(userToSave);
  }

  private Map<String, String> generateToken(User user) {
    var userDetails = userMapper.toUserEntity(user);
    AccessToken accessToken = tokenJpaAdapter.createAccessToken(userDetails, true);
    return Map.of(
        "token", accessToken.getAccessToken(),
        "refreshToken", accessToken.getRefreshToken());
  }
}
