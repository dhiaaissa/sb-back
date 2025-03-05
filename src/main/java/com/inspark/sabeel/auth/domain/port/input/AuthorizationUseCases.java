package com.inspark.sabeel.auth.domain.port.input;

import com.inspark.sabeel.auth.domain.model.AccessToken;
import com.inspark.sabeel.auth.domain.model.AuthUser;
import java.util.UUID;

/**
 * Defines the authorization use cases that can be performed by a user. This interface outlines the
 * operations related to user authentication, account management, and token management.
 */
public interface AuthorizationUseCases {

    /**
     * Authenticates a user with their username and password.
     *
     * @param username The user's username.
     * @param password The user's password.
     * @return An access token for the authenticated user.
     */
    AccessToken signIn(String username, String password);

    /**
     * Refreshes an existing access token.
     *
     * @param refreshToken The refresh token to generate a new access token.
     * @return A new access token.
     */
    AccessToken refreshToken(String refreshToken);

    /**
     * Registers a new user in the system.
     *
     * @param authUser The user details to register.
     * @return An access token for the newly registered user.
     */
    AccessToken signUp(AuthUser authUser);

    //  /**
    //   * Resets a user's password.
    //   *
    //   * @param email The user's email.
    //   * @param password The new password.
    //   * @return The user with the reset password.
    //   */
    //  AuthUser resetPassword(String email, String password);

    /**
     * Changes a user's password.
     *
     * @param token The token to verify the user's identity.
     * @param currentPassword The user's current password.
     * @param newPassword The new password to set.
     * @return The user with the changed password.
     */
    AuthUser changePassword(String token, String currentPassword, String newPassword);

    /**
     * Sets a new password for a user.
     *
     * @param email The user's email.
     * @param password The new password.
     * @return The user with the new password set.
     */
    //  AuthUser setPassword(String email, String password);

    /**
     * Activates a user's account.
     *
     * @param email The email of the user to activate.
     * @return The activated user.
     */
    //  AuthUser activateAccount(String email);

    void sendVerificationEmail(String email);

    void sendResetPasswordEmail(String email);

    /**
     * Logs out a user by invalidating their session.
     *
     * @param id The UUID of the user's session to invalidate.
     */
    void logout(UUID id);

    //
    //  /**
    //   * Requests a password reset for a user.
    //   *
    //   * @param email The email of the user requesting a password reset.
    //   */
    //  void requestResetPassword(String email);

}
