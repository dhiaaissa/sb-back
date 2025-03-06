package com.inspark.sabeel.auth.infra.mapper;

import com.inspark.sabeel.auth.domain.model.AccessToken;
import com.inspark.sabeel.auth.domain.model.AuthUser;
import com.inspark.sabeel.auth.infra.dto.request.PartnerRequestDto;
import com.inspark.sabeel.auth.infra.dto.request.SignupDto;
import com.inspark.sabeel.auth.infra.dto.request.UpdateUserRequestDto;
import com.inspark.sabeel.auth.infra.dto.request.UserRequestDto;
import com.inspark.sabeel.auth.infra.dto.response.AccessTokenDto;
import com.inspark.sabeel.auth.infra.dto.response.UserDto;
import java.util.List;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public abstract class DtoMapper {

    public abstract AccessTokenDto toTokenEntityFromDomain(AccessToken accessToken);

    public abstract UserDto toUserDto(AuthUser user);

    public abstract AuthUser toAuthUser(SignupDto signupDto);

    public abstract AuthUser toAuthUser(UserRequestDto userRequestDto);

    public abstract AuthUser toAuthUser(UpdateUserRequestDto userRequestDto);

    public abstract AuthUser toAuthUser(PartnerRequestDto partnerRequestDto);

    public abstract List<UserDto> toUserDtoList(List<AuthUser> users);
}
