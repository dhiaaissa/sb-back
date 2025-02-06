package com.inspark.sabeel.auth.infra.mapper;

import com.inspark.sabeel.auth.domain.model.AccessToken;
import com.inspark.sabeel.auth.domain.model.AuthUser;
import java.util.List;

import org.keycloak.representations.AccessTokenResponse;
import org.keycloak.representations.idm.UserRepresentation;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public abstract class AuthMapper {

  public abstract AccessToken toToken(AccessTokenResponse user);

  public abstract UserRepresentation toUserRepresentation(AuthUser user);

  public abstract AuthUser toAuthUser(UserRepresentation userRepresentation);

  public abstract List<AuthUser> toAuthUsers(List<UserRepresentation> users);
}
