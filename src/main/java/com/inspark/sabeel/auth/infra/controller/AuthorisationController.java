package com.inspark.sabeel.auth.infra.controller;

import com.inspark.sabeel.auth.domain.model.AccessToken;
import com.inspark.sabeel.auth.domain.model.AuthUser;
import com.inspark.sabeel.auth.domain.port.input.AuthorizationUseCases;
import com.inspark.sabeel.auth.infra.dto.request.*;
import com.inspark.sabeel.auth.infra.dto.response.AccessTokenDto;
import com.inspark.sabeel.auth.infra.mapper.DtoMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/** REST controller for handling authorization-related requests. */
@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
@Tag(name = "Authorization", description = "Endpoints for user authentication and authorization")
public class AuthorisationController {

    private final AuthorizationUseCases authorizationUseCases;
    private final DtoMapper dtoMapper;

    /**
     * Handles user login.
     *
     * @param loginDto the login request data
     * @return the access token
     */
    @Operation(summary = "Login user", description = "Authenticates user credentials and returns an access token.")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "200",
                        description = "Successful login",
                        content =
                                @Content(
                                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                                        schema = @Schema(implementation = AccessTokenDto.class))),
                @ApiResponse(responseCode = "401", description = "Invalid credentials", content = @Content),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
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
    @Operation(summary = "Logout user", description = "Invalidates the user's session.")
    @ApiResponses(
            value = {
                @ApiResponse(responseCode = "200", description = "Successful logout"),
                @ApiResponse(responseCode = "400", description = "Invalid user ID", content = @Content),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    @PostMapping("/logout")
    public void logout(@Parameter(description = "User ID to logout", required = true) @RequestParam UUID id) {
        this.authorizationUseCases.logout(id);
    }

    /**
     * Handles user registration.
     *
     * @param signupDto the signup request data
     * @return the access token
     */
    @Operation(summary = "Register user", description = "Registers a new user and returns an access token.")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "200",
                        description = "Successful registration",
                        content =
                                @Content(
                                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                                        schema = @Schema(implementation = AccessTokenDto.class))),
                @ApiResponse(responseCode = "400", description = "Invalid input data", content = @Content),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    @PostMapping("/register")
    public ResponseEntity<AccessTokenDto> signUp(@RequestBody @Valid SignupDto signupDto) {
        AuthUser authUser = dtoMapper.toAuthUser(signupDto);
        AccessToken accessToken = authorizationUseCases.signUp(authUser);
        AccessTokenDto accessTokenDto = this.dtoMapper.toTokenEntityFromDomain(accessToken);
        return new ResponseEntity<>(accessTokenDto, HttpStatus.OK);
    }

    @Operation(
            summary = "Send verification email",
            description = "Sends a verification email to the user's registered email address.")
    @ApiResponses(
            value = {
                @ApiResponse(responseCode = "200", description = "Verification email sent successfully"),
                @ApiResponse(responseCode = "400", description = "Invalid user ID", content = @Content),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    @PostMapping("/send-verification-email/{id}")
    public void sendVerificationEmail(
            @Parameter(description = "User ID to send verification email", required = true) @PathVariable("id")
                    String id) {
        this.authorizationUseCases.sendVerificationEmail(id);
    }

    @Operation(
            summary = "Send reset password email",
            description = "Sends a reset password email to the user's registered email address if the user exists.")
    @ApiResponses(
            value = {
                @ApiResponse(responseCode = "200", description = "Reset password email sent successfully"),
                @ApiResponse(responseCode = "400", description = "Invalid user ID", content = @Content),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    @PostMapping("/send-reset-password-email/{id}")
    public void sendResetPasswordEmail(
            @Parameter(description = "User ID to send reset password email", required = true) @PathVariable("id")
                    String id) {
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
    @Operation(summary = "Refresh token", description = "Refreshes the access token using a valid refresh token.")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "200",
                        description = "Token refreshed successfully",
                        content =
                                @Content(
                                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                                        schema = @Schema(implementation = AccessToken.class))),
                @ApiResponse(responseCode = "400", description = "Invalid refresh token", content = @Content),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    @PostMapping("/refresh-token")
    public ResponseEntity<AccessToken> refreshToken(
            @Parameter(description = "Refresh token to use for refreshing access", required = true) @RequestParam
                    String refreshToken) {
        return new ResponseEntity<>(this.authorizationUseCases.refreshToken(refreshToken), HttpStatus.OK);
    }
}
