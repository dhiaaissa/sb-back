package com.inspark.sabeel.auth.domain.service;

import static com.inspark.sabeel.notifications.domain.enums.EmailType.*;
import static com.inspark.sabeel.shared.Constants.CODE_LENGTH;
import static com.inspark.sabeel.utils.DateUtils.convertDaysToSeconds;
import static com.inspark.sabeel.utils.DateUtils.isInPast;
import static com.inspark.sabeel.utils.Generators.generateRandomCode;
import static java.time.Instant.now;

import com.inspark.sabeel.auth.domain.enums.CodeStatus;
import com.inspark.sabeel.auth.domain.enums.CodeType;
import com.inspark.sabeel.auth.domain.model.AccessToken;
import com.inspark.sabeel.auth.domain.model.AuthCode;
import com.inspark.sabeel.auth.domain.port.input.AuthUseCases;
import com.inspark.sabeel.auth.domain.port.output.Auth;
import com.inspark.sabeel.auth.domain.port.output.Codes;
import com.inspark.sabeel.exception.BadRequestException;
import com.inspark.sabeel.exception.ExistsException;
import com.inspark.sabeel.exception.GenericException;
import com.inspark.sabeel.exception.NotFoundException;
import com.inspark.sabeel.notifications.domain.enums.EmailType;
import com.inspark.sabeel.notifications.domain.port.output.Emails;
import com.inspark.sabeel.users.domain.model.User;
import com.inspark.sabeel.users.domain.port.output.Users;
import jakarta.mail.MessagingException;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService implements AuthUseCases {



  private final Auth authorisations;
  private final Emails emails;
  private final Codes codes;
  private final Users users;

  // Sign up the user
  @Override
  public User signUp(User authUser, String confirmPassword)
      throws MessagingException {
    checkPassword(authUser.getPassword(), confirmPassword);
    User user = authorisations.signUp(authUser);
    String code = generateCode(user.getId(), user.getEmail(), CodeType.ACTIVATE_ACCOUNT);
    sendEmail(user.getEmail(), code, ACCOUNT_CONFIRMATION);

    return user;
  }

  // Activate the account using the code
  @Override
  public void activateAccount(String receivedCode) throws MessagingException {
    AuthCode authCode = checkCode(receivedCode);
    User user = checkUserById(authCode.getUserId());

    if (isInPast(authCode.getExpireAt())) {
      throw new NotFoundException(
          NotFoundException.NotFoundExceptionType.CODE_EXPIRED, receivedCode);
    }

    // Activate the account
    authorisations.activateAccount(authCode, user);

    // Mark all tokens for the user as used
    List<AuthCode> userTokens =
        codes.findByUserIdAndStatus(user.getId(), CodeStatus.PENDING, CodeType.ACTIVATE_ACCOUNT);
    for (AuthCode token : userTokens) {
      token.setStatus(CodeStatus.USED);
    }
    codes.saveAll(userTokens);
  }

  // Send the activation code to the user
  @Override
  public void sendActivationCode(String code) throws MessagingException {
    AuthCode authCode =
        codes
            .findByCode(code)
            .orElseThrow(
                () ->
                    new NotFoundException(
                        NotFoundException.NotFoundExceptionType.CODE_NOT_FOUND, code));
    User user = checkUserById(authCode.getUserId());
    if (user.isEmailVerified()) {
      throw new ExistsException(ExistsException.ExistsExceptionType.EMAIL_ALREADY_VERIFIED);
    }

    if (isInPast(authCode.getExpireAt())) {
      // Generate a new code if the old one is expired
      String newCode = generateCode(user.getId(), user.getEmail(), CodeType.ACTIVATE_ACCOUNT);
      sendEmail(user.getEmail(), newCode, ACCOUNT_CONFIRMATION);
    } else {
      // Resend the existing code if it is still valid
      sendEmail(user.getEmail(), authCode.getCode(), ACCOUNT_CONFIRMATION);
    }
  }

  // Send the reset password code to the user
  @Override
  public void forgetPassword(String email) throws MessagingException {
    // Get the user
    var user =
        users
            .findByEmail(email)
            .orElseThrow(
                () ->
                    new NotFoundException(
                        NotFoundException.NotFoundExceptionType.USER_NOT_FOUND, email));
    // Generate the code
    String code = generateCode(user.getId(), user.getEmail(), CodeType.RESET_PASSWORD);
    // Send the code to the user
    sendEmail(email, code, RESET_PASSWORD);
  }

  // Reset the password
  @Override
  public void resetPassword(String code, String password, String confirmPassword)
      throws MessagingException {
    // Check if the passwords match
    checkPassword(password, confirmPassword);
    // Check the code without expiration
    AuthCode authCode = checkCode(code);
    // Get the user
    User user = checkUserById(authCode.getUserId());
    if (isInPast(authCode.getExpireAt())) {
      if (user.getPassword() == null) {
        String generateCode = generateCode(user.getId(), user.getEmail(), CodeType.SET_PASSWORD);
        sendEmail(user.getEmail(), generateCode, SET_PASSWORD);
      } else {
        throw new NotFoundException(NotFoundException.NotFoundExceptionType.CODE_EXPIRED, code);
      }
      return;
    }

    // Reset the password
    authorisations.changePassword(user, password);
    authCode.setStatus(CodeStatus.USED);
    codes.save(authCode);
  }

  // Sign in the user
  @Override
  public AccessToken signIn(String email, String password, boolean rememberMe) {
    return authorisations.signIn(email, password, rememberMe);
  }

  @Override
  public AccessToken refreshToken(String refreshToken) {
    return authorisations.refreshToken(refreshToken);
  }

  @Override
  public void changePassword(
      UUID id, String oldPassword, String newPassword, String confirmPassword) {
    // Get the user
    User user = checkUserById(id);

    if (user.getPassword() == null) {
      throw new BadRequestException(BadRequestException.BadRequestExceptionType.NO_PASSWORD);
    }

    // Check if the old password is correct
    try {
      authorisations.signIn(user.getEmail(), oldPassword, false);
    } catch (Exception e) {
      throw new BadRequestException(BadRequestException.BadRequestExceptionType.WRONG_PASSWORD);
    }
    // Check if the new passwords match
    checkPassword(newPassword, confirmPassword);
    // Change the password
    authorisations.changePassword(user, newPassword);
  }

  private void sendEmail(String email, String code, EmailType emailType) throws MessagingException {
    Map<String, Object> properties =
        Map.of(
            "username", email,
            "authCode", code,
            "url", emailType.getFullPath());
    emails.sendEmail(email, emailType, properties);
  }

  private String generateCode(UUID userId, String email, CodeType type) {
    var code = generateRandomCode(CODE_LENGTH);
    AuthCode authCodeToSave =
        AuthCode.builder()
            .code(code)
            .type(type)
            .email(email)
            .status(CodeStatus.PENDING)
            .expireAt(now().plusSeconds(convertDaysToSeconds(2)))
            .userId(userId)
            .build();
    codes.save(authCodeToSave);
    return code;
  }

  private User checkUserById(UUID userId) {
    return users
        .findById(userId)
        .orElseThrow(
            () ->
                new NotFoundException(
                    NotFoundException.NotFoundExceptionType.USER_NOT_FOUND, userId));
  }

  private void checkPassword(String password, String confirmPassword) {
    if (!password.equals(confirmPassword)) {
      throw new BadRequestException(
          BadRequestException.BadRequestExceptionType.PASSWORDS_DO_NOT_MATCH);
    }
  }

  // Check if the code is valid
  private AuthCode checkCode(String receivedCode) {
    // Check if the code exists
    var code =
        codes
            .findByCode(receivedCode)
            .orElseThrow(() -> new GenericException(GenericException.GenericExceptionType.GENERIC));
    // Check if the code is used
    if (code.getStatus().equals(CodeStatus.USED)) {
      throw new GenericException(GenericException.GenericExceptionType.GENERIC);
    }
    return code;
  }
}
