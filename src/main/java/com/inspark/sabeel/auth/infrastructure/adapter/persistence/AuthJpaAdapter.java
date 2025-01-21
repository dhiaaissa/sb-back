package com.inspark.sabeel.auth.infrastructure.adapter.persistence;

import com.inspark.sabeel.auth.domain.enums.CodeStatus;
import com.inspark.sabeel.auth.domain.model.AccessToken;
import com.inspark.sabeel.auth.domain.model.AuthCode;
import com.inspark.sabeel.auth.domain.port.output.Auth;
import com.inspark.sabeel.auth.infrastructure.entity.TokenEntity;
import com.inspark.sabeel.auth.infrastructure.mapper.CodeMapper;
import com.inspark.sabeel.auth.infrastructure.repository.CodeRepository;
import com.inspark.sabeel.exception.BadRequestException;
import com.inspark.sabeel.exception.NotFoundException;
import com.inspark.sabeel.security.JwtService;
import com.inspark.sabeel.shared.annotation.PersistenceAdapter;
import com.inspark.sabeel.users.domain.model.User;
import com.inspark.sabeel.users.infrastructure.entity.UserEntity;
import com.inspark.sabeel.users.infrastructure.mapper.UserMapper;
import com.inspark.sabeel.users.infrastructure.repository.UserRepository;
import java.util.Optional;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;

@PersistenceAdapter
@RequiredArgsConstructor
@Log4j2
public class AuthJpaAdapter implements Auth {

  private final UserRepository userRepository;
  private final UserMapper userMapper;
  private final PasswordEncoder passwordEncoder;
  private final CodeRepository codeRepository;
  private final CodeMapper codeMapper;
  private final SignInService signInService;
  private final SignupService signupService;
  private final JwtService jwtService;
  private final TokenJpaAdapter tokenJpaAdapter;

  @Override
  @Transactional
  public User signUp(User authUser) {
    return signupService.signUp(authUser);
  }

  @Override
  @Transactional
  public void activateAccount(AuthCode authCode, User user) {
    log.info("Activating account for user: {}", user.getEmail());
    var userEntity = userMapper.toUserEntity(user);
    var codeEntity = codeMapper.toCodeEntity(authCode);
    userEntity.setEnabled(true);
    userEntity.setEmailVerified(true);
    userRepository.save(userEntity);
    codeEntity.setStatus(CodeStatus.USED);
    codeRepository.save(codeEntity);
    log.info("Account activated for user: {}", user.getEmail());
  }

  @Override
  public AccessToken signIn(String email, String password, boolean rememberMe) {
    return signInService.signIn(email, password, rememberMe);
  }

  @Override
  public void changePassword(User user, String newPassword) {
    log.info("Changing password for user: {}", user.getEmail());
    user.setPassword(passwordEncoder.encode(newPassword));
    UserEntity userEntity = userMapper.toUserEntity(user);
    userRepository.save(userEntity);
    log.info("Password changed successfully for user: {}", user.getEmail());
  }

  @Override
  public Optional<User> findByEmail(String email) {
    return userRepository.findByEmail(email).map(userMapper::toUser);
  }

  @Override
  public AccessToken refreshToken(String refreshToken) {
    String userId = jwtService.extractUsername(refreshToken);
    boolean isRefreshToken = jwtService.extractIsRefreshToken(refreshToken);
    boolean rememberMe = jwtService.extractRememberMe(refreshToken);
    if (!jwtService.isRefreshTokenValid(refreshToken, userId) || !isRefreshToken) {
      throw new BadRequestException(BadRequestException.BadRequestExceptionType.INVALID_TOKEN);
    }
    TokenEntity token =
        tokenJpaAdapter
            .findRefreshToken(refreshToken)
            .orElseThrow(
                () ->
                    new NotFoundException(NotFoundException.NotFoundExceptionType.TOKEN_NOT_FOUND));
    if (token.isUsed()) {
      throw new BadRequestException(BadRequestException.BadRequestExceptionType.TOKEN_USED);
    }
    token.setUsed(true);
    tokenJpaAdapter.setTokenAsUsed(token);
    UserEntity user =
        userRepository
            .findById(UUID.fromString(userId))
            .orElseThrow(
                () ->
                    new NotFoundException(NotFoundException.NotFoundExceptionType.USER_NOT_FOUND));
    return tokenJpaAdapter.createAccessToken(user, rememberMe);
  }
}
