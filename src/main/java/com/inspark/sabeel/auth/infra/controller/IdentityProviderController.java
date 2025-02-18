package com.inspark.sabeel.auth.infra.controller;

import com.inspark.sabeel.auth.domain.enums.Role;
import com.inspark.sabeel.auth.domain.model.AuthUser;
import com.inspark.sabeel.auth.domain.service.IdentityProviderService;
import com.inspark.sabeel.auth.infra.dto.request.GetAllEmployeesDto;
import com.inspark.sabeel.auth.infra.dto.request.UpdateUserRequestDto;
import com.inspark.sabeel.auth.infra.dto.request.UserRequestDto;
import com.inspark.sabeel.auth.infra.dto.response.UserDto;
import com.inspark.sabeel.auth.infra.mapper.DtoMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/idp")
@RequiredArgsConstructor
public class IdentityProviderController {

  private final IdentityProviderService identityProviderService;
  private final DtoMapper dtoMapper;

  /**
   * Retrieves a user by ID.
   *
   * @param userId the user ID
   * @return the user
   */
  @GetMapping("/{userId}")
  public ResponseEntity<UserDto> getById(@PathVariable("userId") String userId) {
    AuthUser user = this.identityProviderService.findById(userId);
    return new ResponseEntity<>(dtoMapper.toUserDto(user), HttpStatus.OK);
  }

  /**
   * Retrieves a user by email.
   *
   * @param email the user email
   * @return the user
   */
  @GetMapping("/email/{email}")
  public ResponseEntity<UserDto> getByEmail(@PathVariable("email") String email) {
    AuthUser user = this.identityProviderService.findByEmail(email);
    return new ResponseEntity<>(dtoMapper.toUserDto(user), HttpStatus.OK);
  }

  /**
   * Retrieves a user by username.
   *
   * @param username the user username
   * @return the user
   */
  @GetMapping("/username/{username}")
  public ResponseEntity<UserDto> getByUsername(@PathVariable("username") String username) {
    AuthUser user = this.identityProviderService.findByUsername(username).orElse(null);
    return new ResponseEntity<>(dtoMapper.toUserDto(user), HttpStatus.OK);
  }

  /**
   * Retrieves a user by custom attribute.
   *
   * @param query the custom attribute query
   * @return the user
   */
  @Operation(
      summary = "Retrieves a user by custom attribute",
      description = "Query format: key:value (e.g., phoneNumber:54750526 or email:test@mail.com)")
  @GetMapping("/custom/{query}")
  public ResponseEntity<List<UserDto>> getByCustomAttribute(
      @Parameter(
              description = "Custom attribute query in the format key:value",
              example = "phoneNumber:54750526")
          @PathVariable("query")
          String query) {
    List<AuthUser> user = this.identityProviderService.findByCustomAttribute(query);
    return new ResponseEntity<>(dtoMapper.toUserDtoList(user), HttpStatus.OK);
  }

  /**
   * Retrieves all users with a specified role.
   *
   * @param role the role to filter by
   * @return the list of users
   */
  @GetMapping("/role/{role}")
  public ResponseEntity<List<UserDto>> getByRole(@PathVariable("role") Role role) {
    List<AuthUser> users = this.identityProviderService.findByRole(role);
    return new ResponseEntity<>(dtoMapper.toUserDtoList(users), HttpStatus.OK);
  }

  /**
   * Retrieves all users with a specified group.
   *
   * @param group the group to filter by
   * @return the list of users
   */
  @GetMapping("/group/{group}")
  public ResponseEntity<List<UserDto>> getByGroup(@PathVariable("group") String group) {
    List<AuthUser> users = this.identityProviderService.findByGroup(group);
    return new ResponseEntity<>(dtoMapper.toUserDtoList(users), HttpStatus.OK);
  }

  /**
   * Creates a new user.
   *
   * @param userRequestDto the user request data
   * @return the created user
   */
  @PostMapping("/create")
  public ResponseEntity<UserDto> create(@RequestBody @Valid UserRequestDto userRequestDto) {
    AuthUser authUser = dtoMapper.toAuthUser(userRequestDto);
    authUser = this.identityProviderService.create(authUser);
    return new ResponseEntity<>(dtoMapper.toUserDto(authUser), HttpStatus.OK);
  }

  /**
   * Updates an existing user.
   *
   * @param userRequestDto the user request data
   * @return the updated user
   */
  @PutMapping("/update")
  public ResponseEntity<UserDto> update(@RequestBody @Valid UpdateUserRequestDto userRequestDto) {
    AuthUser authUser = dtoMapper.toAuthUser(userRequestDto);
    authUser = this.identityProviderService.update(authUser);
    return new ResponseEntity<>(dtoMapper.toUserDto(authUser), HttpStatus.OK);
  }

  /**
   * Retrieves all users with specified roles.
   *
   * @param roles the roles to filter by
   * @return the list of users
   */
  @PostMapping("/all")
  public ResponseEntity<List<UserDto>> getAll(@RequestBody GetAllEmployeesDto roles) {
    List<AuthUser> users = this.identityProviderService.findAll(roles.roles());
    return new ResponseEntity<>(dtoMapper.toUserDtoList(users), HttpStatus.OK);
  }

  /**
   * Enables a user's active status.
   *
   * @param userId The ID of the user to enable.
   * @return The user with the enabled status.
   */
  @PutMapping("/enable/{userId}")
  public ResponseEntity<UserDto> enableUser(@PathVariable String userId) {
    AuthUser user = this.identityProviderService.enableUser(userId);
    return new ResponseEntity<>(dtoMapper.toUserDto(user), HttpStatus.OK);
  }

  /**
   * Disables a user's active status.
   *
   * @param userId The ID of the user to disable.
   * @return The user with the disabled status.
   */
  @PutMapping("/disable/{userId}")
  public ResponseEntity<UserDto> disableUser(@PathVariable String userId) {
    AuthUser user = this.identityProviderService.disableUser(userId);
    return new ResponseEntity<>(dtoMapper.toUserDto(user), HttpStatus.OK);
  }

  /**
   * Deletes a user.
   *
   * @param userId the user ID
   */
  @DeleteMapping
  public void delete(String userId) {
    identityProviderService.deleteById(userId);
  }
}
