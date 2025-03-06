package com.inspark.sabeel.auth.infra.controller;

import com.inspark.sabeel.auth.domain.model.AccessToken;
import com.inspark.sabeel.auth.domain.model.AuthUser;
import com.inspark.sabeel.auth.domain.port.input.AuthorizationUseCases;
import com.inspark.sabeel.auth.infra.dto.request.*;
import com.inspark.sabeel.auth.infra.dto.response.AccessTokenDto;
import com.inspark.sabeel.auth.infra.mapper.DtoMapper;
import jakarta.validation.Valid;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/** REST controller for handling authorization-related requests. */
@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthorisationController {

    private final AuthorizationUseCases authorizationUseCases;
    private final DtoMapper dtoMapper;

    /**
     * Handles user login.
     *
     * @param loginDto the login request data
     * @return the access token
     */
    @PostMapping("/login")
    public ResponseEntity<AccessTokenDto> login(@RequestBody @Valid LoginDto loginDto) {
        AccessToken accessToken = this.authorizationUseCases.signIn(loginDto.email(), loginDto.password());
        AccessTokenDto accessTokenDto = this.dtoMapper.toTokenEntityFromDomain(accessToken);
        return new ResponseEntity<>(accessTokenDto, HttpStatus.OK);
    }

    /**
     * Handles user logout.
     *
     * @param id the user ID
     */
    @PostMapping("/logout")
    public void logout(@RequestParam UUID id) {
        this.authorizationUseCases.logout(id);
    }

    /**
     * Handles user registration.
     *
     * @param signupDto the signup request data
     * @return the access token
     */
    @PostMapping("/register")
    public ResponseEntity<AccessTokenDto> signUp(@RequestBody @Valid SignupDto signupDto) {
        AuthUser authUser = dtoMapper.toAuthUser(signupDto);
        AccessToken accessToken = authorizationUseCases.signUp(authUser);
        AccessTokenDto accessTokenDto = this.dtoMapper.toTokenEntityFromDomain(accessToken);
        return new ResponseEntity<>(accessTokenDto, HttpStatus.OK);
    }

    @PostMapping("/send-verification-email/{id}")
    public void sendVerificationEmail(@PathVariable String id) {
        this.authorizationUseCases.sendVerificationEmail(id);
    }

    @PostMapping("/send-reset-password-email/{id}")
    public void sendResetPasswordEmail(@PathVariable String id) {
        this.authorizationUseCases.sendResetPasswordEmail(id);
    }

    /**
     * Sets the password for the authenticated user.
     *
     * @param password the new password
     * @return the updated user
     */
    //  @PostMapping("/set-password")
    //  public ResponseEntity<UserDto> setPassword(
    //      @RequestParam("code") String code, @RequestBody @Valid PasswordDto password) {
    //    AuthUser user = this.authorizationUseCases.setPassword(code, password.password());
    //    return new ResponseEntity<>(dtoMapper.toUserDto(user), HttpStatus.OK);
    //  }

    /**
     * Activates a user account.
     *
     * @param activationCode the activation code
     * @return the activated user
     */
    //  @PostMapping("/activate-account")
    //  public ResponseEntity<UserDto> activateAccount(@RequestParam("code") String activationCode) {
    //    AuthUser user = authorizationUseCases.activateAccount(activationCode);
    //    return new ResponseEntity<>(dtoMapper.toUserDto(user), HttpStatus.OK);
    //  }

    /**
     * Resets the password for a user.
     *
     * @param activationCode the activation code
     * @param password the new password
     * @return the updated user
     */
    //  @PutMapping("/reset-password")
    //  public ResponseEntity<UserDto> resetPassword(
    //      @RequestParam("code") String activationCode, @RequestBody @Valid PasswordDto password) {
    //    AuthUser user = authorizationUseCases.resetPassword(activationCode, password.password());
    //    return new ResponseEntity<>(dtoMapper.toUserDto(user), HttpStatus.OK);
    //  }

    /**
     * Changes the password for the authenticated user.
     *
     * @param password the password change request data
     * @return the updated user
     */
    //  @PutMapping("/change-password")
    //  public ResponseEntity<UserDto> changePassword(@RequestBody @Valid ChangePasswordDto password)
    // {
    //    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
    //    String id = authentication.getName();
    //    AuthUser user =
    //        authorizationUseCases.changePassword(
    //            id, password.currentPassword(), password.newPassword());
    //    return new ResponseEntity<>(dtoMapper.toUserDto(user), HttpStatus.OK);
    //  }

    /**
     * Requests a password reset for a user.
     *
     * @param emaildto the email request data
     */
    //  @PostMapping("/request-password-reset")
    //  public void requestPasswordReset(@RequestBody @Valid EmailDto emaildto) {
    //    authorizationUseCases.requestResetPassword(emaildto.email());
    //  }

    /**
     * Handles the token refresh request.
     *
     * @param refreshToken the refresh token provided by the client
     * @return a new access token if the refresh token is valid
     */
    @PostMapping("/refresh-token")
    public ResponseEntity<AccessToken> refreshToken(@RequestParam String refreshToken) {
        return new ResponseEntity<>(this.authorizationUseCases.refreshToken(refreshToken), HttpStatus.OK);
    }
}
