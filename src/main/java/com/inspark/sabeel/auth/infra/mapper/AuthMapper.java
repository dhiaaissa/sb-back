package com.inspark.sabeel.auth.infra.mapper;

import com.inspark.sabeel.auth.domain.model.AccessToken;
import com.inspark.sabeel.auth.domain.model.AuthUser;
import java.time.Instant;
import org.keycloak.representations.AccessTokenResponse;
import org.keycloak.representations.idm.UserRepresentation;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public abstract class AuthMapper {

    public abstract AccessToken toToken(AccessTokenResponse user);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    public abstract AuthUser partialUpdate(AuthUser user, @MappingTarget AuthUser authUser);

    public abstract UserRepresentation toUserRepresentation(AuthUser user);

    @Mapping(target = "createdAt", source = "createdTimestamp", qualifiedByName = "getCreatedTimeStamp")
    public abstract AuthUser toAuthUser(UserRepresentation userRepresentation);

    @Named("getCreatedTimeStamp")
    public Instant getCreatedTimeStamp(Long createdTimestamp) {
        return Instant.ofEpochMilli(createdTimestamp);
    }
}
