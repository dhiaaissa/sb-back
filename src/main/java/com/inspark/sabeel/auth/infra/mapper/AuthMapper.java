package com.inspark.sabeel.auth.infra.mapper;

import com.inspark.sabeel.auth.domain.model.AccessToken;
import com.inspark.sabeel.auth.domain.model.AuthUser;
import org.keycloak.representations.AccessTokenResponse;
import org.keycloak.representations.idm.UserRepresentation;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.time.Instant;

@Mapper(componentModel = "spring")
public abstract class AuthMapper {

  public abstract AccessToken toToken(AccessTokenResponse user);

  public abstract UserRepresentation toUserRepresentation(AuthUser user);

  @Mapping(
      target = "createdAt",
      source = "createdTimestamp",
      qualifiedByName = "getCreatedTimeStamp")
  public abstract AuthUser toAuthUser(UserRepresentation userRepresentation);

  @Named("getCreatedTimeStamp")
  public Instant getCreatedTimeStamp(Long createdTimestamp) {
    return Instant.ofEpochMilli(createdTimestamp);
  }
}
