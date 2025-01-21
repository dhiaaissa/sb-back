package com.inspark.sabeel.auth.infrastructure.adapter.persistence;

import static com.inspark.sabeel.utils.TokenUtils.createClaims;
import static com.inspark.sabeel.utils.TokenUtils.createRefreshClaims;

import com.inspark.sabeel.auth.domain.enums.TokenType;
import com.inspark.sabeel.auth.domain.model.AccessToken;
import com.inspark.sabeel.auth.infrastructure.entity.TokenEntity;
import com.inspark.sabeel.auth.infrastructure.repository.TokenRepository;
import com.inspark.sabeel.security.JwtService;
import com.inspark.sabeel.users.infrastructure.entity.UserEntity;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class TokenJpaAdapter {

  private final TokenRepository tokenRepository;
  private final JwtService jwtService;

  public void saveRefreshToken(UUID userID, String jwtToken) {
    var token =
        TokenEntity.builder()
            .userId(userID)
            .token(jwtToken)
            .tokenType(TokenType.REFRESH)
            .used(false)
            .build();
    tokenRepository.save(token);
  }

  public Optional<TokenEntity> findRefreshToken(String token) {
    return tokenRepository.findByToken(token);
  }

  public void setTokenAsUsed(TokenEntity token) {
    token.setUsed(true);
    tokenRepository.save(token);
  }

  public AccessToken createAccessToken(UserEntity user, boolean rememberMe) {
    Map<String, Object> claims = createClaims(user);
    Map<String, Object> refreshClaims = createRefreshClaims(rememberMe);
    var newToken = jwtService.generateToken(claims, user);
    var newRefreshToken = jwtService.generateRefreshToken(refreshClaims, user, rememberMe);
    saveRefreshToken(user.getId(), newRefreshToken);
    return AccessToken.builder().accessToken(newToken).refreshToken(newRefreshToken).build();
  }
}
