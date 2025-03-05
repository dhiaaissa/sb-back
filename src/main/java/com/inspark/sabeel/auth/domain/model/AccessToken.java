package com.inspark.sabeel.auth.domain.model;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class AccessToken {

    protected String token;
    protected long expiresIn;
    protected long refreshExpiresIn;
    protected String refreshToken;
}
