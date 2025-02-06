package com.inspark.sabeel.auth.domain.service;

import com.inspark.sabeel.auth.domain.model.AccessToken;
import com.inspark.sabeel.auth.domain.model.AuthUser;
import com.inspark.sabeel.auth.domain.port.input.AuthorizationUseCases;
import com.inspark.sabeel.auth.domain.port.output.Authorizations;
import com.inspark.sabeel.exception.NotFoundException;
import com.inspark.sabeel.shared.annotation.DomainService;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@DomainService
@Slf4j
@RequiredArgsConstructor
public class AuthorizationService implements AuthorizationUseCases {

  private final Authorizations authorizations;

  @Override
  public AccessToken signIn(String email, String password) {
    return authorizations.signIn(email, password);
  }

  @Override
  public AccessToken refreshToken(String refreshToken) {
    return authorizations.refreshToken(refreshToken);
  }

  @Override
  public AccessToken signUp(AuthUser authUser) {
    AuthUser createdAuthUser = authorizations.signUp(authUser);
    //    sendEmail(createdAuthUser, ACTIVATE_ACCOUNT);
    return this.signIn(authUser.getEmail(), authUser.getPassword());
  }

  @Override
  public AuthUser create(AuthUser authUser) {
    AuthUser createdAuthUser = authorizations.create(authUser);
    //    sendEmail(createdAuthUser, SET_PASSWORD);
    return createdAuthUser;
  }

  @Override
  public AuthUser update(AuthUser authUser) {

    AuthUser existingUser = this.getById(authUser.getId());
    if (!authUser.getEmail().equalsIgnoreCase(existingUser.getEmail())) {
      //      sendEmail(existingUser, EMAIL_UPDATED);
      //      sendEmail(authUser, ACTIVATE_ACCOUNT);
      authUser.setEmailVerified(false);
    }

    return authorizations.update(authUser);
  }

  @Override
  public AuthUser getById(String id) {
    return authorizations
        .getById(id)
        .orElseThrow(
            () -> new NotFoundException(NotFoundException.NotFoundExceptionType.USER_NOT_FOUND));
  }

  @Override
  public List<AuthUser> getAll(List<String> roles) {
    return authorizations.getAll(roles);
  }

  @Override
  public AuthUser toggleUserStatus(String userId) {
    return authorizations.toggle(userId);
  }

  //
  //  @Override
  //  public AuthUser activateAccount(String code) {
  //    CodeModel codeModel = codes.findByCode(code);
  //    if (codeModel == null
  //        || codeModel.getStatus().equals(CodeStatus.USED)
  //        || Instant.now().isAfter(codeModel.getExpirationDate())) {
  //      throw new AuthorizationException(
  //          AuthorizationException.AuthorizationExceptionType.USER_TEMPORARY_TOKEN_INVALID);
  //    }
  //    // checkAndUpdateTemporaryToken(codeModel.getEmail(), ACTIVATE_ACCOUNT);
  //    AuthUser authUser = authorizations.activateAccount(codeModel.getEmail());
  //    codeModel.setStatus(CodeStatus.USED);
  //    codes.update(codeModel);
  //    return authUser;
  //  }

  @Override
  public void logout(UUID id) {
    authorizations.logout(id.toString());
  }

  //  @Override
  //  public void requestResetPassword(String email) {
  //    AuthUser authUser =
  //        authorizations
  //            .getByEmail(email)
  //            .orElseThrow(
  //                () ->
  //                    new
  // NotFoundException(NotFoundException.NotFoundExceptionType.USER_NOT_FOUND));
  //    sendEmail(authUser, EmailType.RESET_PASSWORD);
  //  }
  //
  @Override
  public void delete(String userId) {
    authorizations.delete(userId);
  }
  //
  //  @Override
  //  public AuthUser resetPassword(String code, String password) {
  //    CodeModel codeModel = codes.findByCode(code);
  //    if (codeModel == null
  //        || codeModel.getStatus().equals(CodeStatus.USED)
  //        || Instant.now().isAfter(codeModel.getExpirationDate())) {
  //      throw new AuthorizationException(
  //          AuthorizationException.AuthorizationExceptionType.USER_TEMPORARY_TOKEN_INVALID);
  //    }
  //    AuthUser authUser = authorizations.resetPassword(codeModel.getEmail(), password);
  //    // checkAndUpdateTemporaryToken(codeModel.getEmail(), EmailType.RESET_PASSWORD);
  //    codeModel.setStatus(CodeStatus.USED);
  //    codes.update(codeModel);
  //    return authUser;
  //  }
  //
  //  @Override
  //  public AuthUser changePassword(String userId, String currentPassword, String newPassword) {
  //    return authorizations.changePassword(userId, currentPassword, newPassword);
  //  }
  //
  //  @Override
  //  public AuthUser setPassword(String code, String password) {
  //    CodeModel codeModel = codes.findByCode(code);
  //    if (codeModel == null
  //        || codeModel.getStatus().equals(CodeStatus.USED)
  //        || Instant.now().isAfter(codeModel.getExpirationDate())) {
  //      throw new AuthorizationException(
  //          AuthorizationException.AuthorizationExceptionType.USER_TEMPORARY_TOKEN_INVALID);
  //    }
  //    // checkAndUpdateTemporaryToken(email, SET_PASSWORD);
  //    AuthUser authUser = authorizations.resetPassword(codeModel.getEmail(), password);
  //    codeModel.setStatus(CodeStatus.USED);
  //    codes.update(codeModel);
  //    return authUser;
  //  }
  //
  //  private void sendEmail(AuthUser authUser, EmailType emailType) {
  //    EmailRecipient emailRecipient =
  //        new EmailRecipient(authUser.getFirstName(), authUser.getEmail(), authUser.getRoles());
  //    var activationCode = "";
  //    if (emailType.equals(ACTIVATE_ACCOUNT)) {
  //      activationCode = GenerateActivationCode.generate(); // Generate a 6 digit activation code
  //    } else {
  //      activationCode = UUID.randomUUID().toString(); // Generate unique activation code
  //    }
  //    long threeDaysInMilliseconds = Duration.ofDays(3).toMillis();
  //    if (!emailType.equals(EMAIL_UPDATED)) {
  //      var expirationDate =
  //          new Date(System.currentTimeMillis() + threeDaysInMilliseconds).toInstant();
  //      var code =
  //          CodeModel.builder()
  //              .code(activationCode)
  //              .userId(UUID.fromString(authUser.getId()))
  //              .email(authUser.getEmail())
  //              .expirationDate(expirationDate)
  //              .purpose(emailType)
  //              .build();
  //
  //      codes.create(code);
  //    }
  //
  //    try {
  //      emails.sendEmail(emailType, emailRecipient, activationCode);
  //    } catch (Exception e) {
  //      logger.error("Error sending email", e);
  //    }
  //  }
  //
  //  private void checkAndUpdateTemporaryToken(String value, EmailType emailType) {
  //    CodeModel codeModel = codes.findByEmailAndPurpose(value, emailType);
  //    if (codeModel == null || Instant.now().isAfter(codeModel.getExpirationDate())) {
  //      throw new AuthorizationException(
  //          AuthorizationException.AuthorizationExceptionType.USER_TEMPORARY_TOKEN_INVALID);
  //    }
  //    codes.delete(codeModel.getId());
  //  }
}
