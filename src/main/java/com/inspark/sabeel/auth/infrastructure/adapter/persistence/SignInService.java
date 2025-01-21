package com.inspark.sabeel.auth.infrastructure.adapter.persistence;

import static com.inspark.sabeel.utils.DateUtils.*;

import com.inspark.sabeel.auth.domain.model.AccessToken;
import com.inspark.sabeel.exception.NotFoundException;
import com.inspark.sabeel.users.infrastructure.entity.UserEntity;
import com.inspark.sabeel.users.infrastructure.repository.UserRepository;
import java.time.Duration;
import java.time.Instant;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.LockedException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
@Log4j2
public class SignInService {

  private static final int MAX_FAILED_ATTEMPTS = 5;
  private final AuthenticationManager authenticationManager;
  private final TokenJpaAdapter tokenJpaAdapter;
  private final UserRepository userRepository;

  public AccessToken signIn(String email, String password, boolean rememberMe) {
    log.info("Signing in user: {}", email);
    UserEntity user =
        userRepository
            .findByEmail(email)
            .orElseThrow(
                () ->
                    new NotFoundException(NotFoundException.NotFoundExceptionType.USER_NOT_FOUND));
    checkAccountLock(user);
    try {
      authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(email, password));
      user.setFailedLoginAttempts((short) 0);
      userRepository.save(user);
      return tokenJpaAdapter.createAccessToken(user, rememberMe);
    } catch (AuthenticationException e) {
      handleFailedLogin(user);
      throw e;
    }
  }

  /**
   * Check if the user account is locked and unlock it if the lockout time has passed Otherwise,
   * throw an exception with the time remaining until the account is unlocked
   */
  private void checkAccountLock(UserEntity user) {
    if (user.isAccountLocked()) {
      Instant unlockTime = user.getLockoutTime();
      if (isInPast(unlockTime)) {
        unlockAccount(user);
        log.info("User account unlocked after 2 hours: {}", user.getEmail());
      } else {
        Duration duration = calculateDuration(Instant.now(), unlockTime);
        long hours = duration.toHours();
        long minutes = duration.toMinutes() % 60;
        long seconds = duration.getSeconds() % 60;

        throw new LockedException(
            String.format(
                "Account is locked. Please try again in %d hours %d minutes and %d seconds. Or contact support.",
                hours, minutes, seconds));
      }
    }
  }

  /**
   * Handle failed login attempts If the user has failed to log in 5 times, lock the account for 2
   * hours Otherwise, increment the failed login attempts
   */
  private void handleFailedLogin(UserEntity user) {
    short failedAttempts = (short) (user.getFailedLoginAttempts() + 1);
    user.setFailedLoginAttempts(failedAttempts);

    if (failedAttempts >= MAX_FAILED_ATTEMPTS && !user.isEnabled() && !user.isAccountLocked()) {
      user.setAccountLocked(true);
      user.setLockoutTime(Instant.now().plusSeconds(convertHoursToSeconds(2)));
      log.warn("User account locked due to too many failed attempts: {}", user.getEmail());
    }
    userRepository.save(user);
    log.warn("Authentication failed for user: {}", user.getEmail());
  }

  /** Unlock the user account */
  private void unlockAccount(UserEntity user) {
    user.setAccountLocked(false);
    user.setFailedLoginAttempts((short) 0);
    user.setLockoutTime(null);
    userRepository.save(user);
  }

  /**
   * Unlock accounts that have been locked for more than 2 hours This method is scheduled to run
   * every hour
   */
  @Scheduled(fixedRate = 3600000)
  public void unlockExpiredAccounts() {
    List<UserEntity> lockedUsers = userRepository.findAllByAccountLockedTrue();

    for (UserEntity user : lockedUsers) {
      if (user.getLockoutTime() != null && isInPast(user.getLockoutTime())) {
        unlockAccount(user);
        log.info("Unlocked account for user: {}", user.getEmail());
      }
    }
  }
}
