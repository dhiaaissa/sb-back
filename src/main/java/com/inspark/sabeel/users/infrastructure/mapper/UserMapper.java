package com.inspark.sabeel.users.infrastructure.mapper;

import static org.mapstruct.NullValuePropertyMappingStrategy.IGNORE;

import com.inspark.sabeel.auth.domain.model.AuthUser;
import com.inspark.sabeel.purchase.infra.dto.response.UserPurchaseDto;
import com.inspark.sabeel.shared.CycleAvoidingMappingContext;
import com.inspark.sabeel.shared.DoIgnore;
import com.inspark.sabeel.survey.infrastructure.dto.response.UserResponseDto;
import com.inspark.sabeel.users.domain.model.User;
import com.inspark.sabeel.users.domain.model.UserMetaData;
import com.inspark.sabeel.users.infrastructure.dto.request.UpdateProfileRequest;
import com.inspark.sabeel.users.infrastructure.dto.response.*;
import com.inspark.sabeel.users.infrastructure.entity.AdminEntity;
import com.inspark.sabeel.users.infrastructure.entity.UserEntity;
import org.mapstruct.*;

@Mapper(
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        componentModel = MappingConstants.ComponentModel.SPRING,
        nullValuePropertyMappingStrategy = IGNORE)
public abstract class UserMapper {

    public abstract UserEntity mapToUserEntity(
            User user, @Context CycleAvoidingMappingContext cycleAvoidingMappingContext);

    public abstract User mapToUser(
            UserEntity userEntity, @Context CycleAvoidingMappingContext cycleAvoidingMappingContext);

    @DoIgnore
    public UserEntity toUserEntity(User user) {
        return mapToUserEntity(user, new CycleAvoidingMappingContext());
    }

    public abstract UserEntity toUserFromAuthUsedr(AuthUser authUser);

    public abstract AdminEntity toAdminFromAuthUsedr(AuthUser authUser);

    public abstract UserMetaData toUserMetaData(User user);

    @DoIgnore
    public User toUser(UserEntity userEntity) {
        return mapToUser(userEntity, new CycleAvoidingMappingContext());
    }

    public abstract UserDto toUserDto(User user);

	public abstract UserDto toUserMetaData(UserMetaData userMetaData);

	public abstract UserPurchaseDto toUserRessourcesDto(User user);

    @Mapping(target = "id", ignore = true)
    public abstract UserEntity updateUserFromProfileUpdateRequest(
            UpdateProfileRequest updateProfileRequest, @MappingTarget UserEntity user);

@DoIgnore
	public UserSupportDto toUserSupportDto(User user) {
	    return mapToUserSupportDto(user, new CycleAvoidingMappingContext());
	}

	protected abstract UserSupportDto mapToUserSupportDto(
	        User user, @Context CycleAvoidingMappingContext cycleAvoidingMappingContext);

}
