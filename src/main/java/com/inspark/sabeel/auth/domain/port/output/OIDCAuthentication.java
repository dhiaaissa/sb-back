package com.inspark.sabeel.auth.domain.port.output;

import com.inspark.sabeel.auth.domain.model.AccessToken;
import com.inspark.sabeel.auth.domain.model.AuthUser;
import com.inspark.sabeel.exception.AuthorizationException;
import com.inspark.sabeel.exception.NotFoundException;

public interface OIDCAuthentication {
    AccessToken signIn(String username, String password);

    void signUp(AuthUser authUser);

    AccessToken refreshToken(String refreshToken) throws AuthorizationException, NotFoundException;

    AuthUser resetPassword(String email, String password);

    void sendResetPasswordEmail(String userId);

    void sendVerificationEmail(String userId);

    AuthUser changePassword(String token, String oldPassword, String newPassword);

    AuthUser activateAccount(String email);

    void logout(String userId);
}
