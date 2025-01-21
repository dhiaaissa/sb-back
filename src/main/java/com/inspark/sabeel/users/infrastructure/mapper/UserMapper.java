package com.inspark.sabeel.users.infrastructure.mapper;

import static org.mapstruct.NullValuePropertyMappingStrategy.IGNORE;

import com.inspark.sabeel.auth.domain.model.Role;
import com.inspark.sabeel.auth.infrastructure.dto.request.SignUpDto;
import com.inspark.sabeel.auth.infrastructure.dto.response.SignUpResponseDto;
import com.inspark.sabeel.shared.CycleAvoidingMappingContext;
import com.inspark.sabeel.shared.DoIgnore;
import com.inspark.sabeel.users.domain.model.User;
import com.inspark.sabeel.users.infrastructure.dto.request.AddAdminRequest;
import com.inspark.sabeel.users.infrastructure.dto.request.UpdateProfileRequest;
import com.inspark.sabeel.users.infrastructure.dto.response.*;
import com.inspark.sabeel.users.infrastructure.entity.UserEntity;
import com.inspark.sabeel.users.infrastructure.entity.UserEntityForNotification;
import com.inspark.sabeel.users.infrastructure.entity.UserEntityInfo;
import java.util.Collections;
import java.util.List;
import org.mapstruct.Context;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = IGNORE)
public abstract class UserMapper {


  // User Mapping Methods
  public abstract User toAuthUserFromDto(SignUpDto signupDto);

  public abstract UserEntity mapToUserEntity(
      User user, @Context CycleAvoidingMappingContext cycleAvoidingMappingContext);

  public abstract User mapToUser(
      UserEntity userEntity, @Context CycleAvoidingMappingContext cycleAvoidingMappingContext);

  @DoIgnore
  public UserEntity toUserEntity(User user) {
   return mapToUserEntity(user, new CycleAvoidingMappingContext());
  }

  @DoIgnore
  public User toUser(UserEntity userEntity) {
    return mapToUser(userEntity, new CycleAvoidingMappingContext());
  }

  public abstract User toUser(AddAdminRequest addAdminRequest);

  public abstract UserDto toUserDto(User user);

  public abstract AdminDto toAdminDto(User user);

  public abstract User toUserFromProjection(UserEntityInfo userEntityInfo);

  public abstract User toUserFromNotificationProjection(UserEntityForNotification userEntity);

  @Mapping(target = "id", ignore = true)
  public abstract UserEntity updateUserFromProfileUpdateRequest(
      UpdateProfileRequest updateProfileRequest, @MappingTarget UserEntity user);

  public abstract SignUpResponseDto toSignUpResponseDto(User user);

  // Role Mapping Methods
  protected List<String> mapRolesToRoleNames(List<Role> roles) {
    if (roles == null) {
      return Collections.emptyList();
    }
    return roles.stream().map(role -> role.getName().name()).toList();
  }

}
