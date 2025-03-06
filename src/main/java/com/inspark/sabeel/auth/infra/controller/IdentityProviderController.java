package com.inspark.sabeel.auth.infra.controller;

import com.inspark.sabeel.auth.domain.enums.Locale;
import com.inspark.sabeel.auth.domain.enums.Role;
import com.inspark.sabeel.auth.domain.model.AuthUser;
import com.inspark.sabeel.auth.domain.port.input.IdentityProviderUseCases;
import com.inspark.sabeel.auth.infra.dto.request.PartnerRequestDto;
import com.inspark.sabeel.auth.infra.dto.request.UpdateUserRequestDto;
import com.inspark.sabeel.auth.infra.dto.request.UserRequestDto;
import com.inspark.sabeel.auth.infra.dto.response.UserDto;
import com.inspark.sabeel.auth.infra.mapper.DtoMapper;
import com.inspark.sabeel.shared.pagination.CustomPage;
import com.inspark.sabeel.shared.pagination.PageMapper;
import com.inspark.sabeel.shared.pagination.PaginationUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/idp")
@RequiredArgsConstructor
public class IdentityProviderController {

    private final IdentityProviderUseCases identityProviderUseCases;
    private final DtoMapper dtoMapper;

    /**
     * Retrieves a user by ID.
     *
     * @param userId the user ID
     * @return the user
     */
    @GetMapping("/{userId}")
    public ResponseEntity<UserDto> getById(@PathVariable("userId") String userId) {
        AuthUser user = this.identityProviderUseCases.findById(userId);
        return new ResponseEntity<>(dtoMapper.toUserDto(user), HttpStatus.OK);
    }

    @GetMapping("/me")
    public ResponseEntity<UserDto> getMe() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        AuthUser user = this.identityProviderUseCases.findById(authentication.getName());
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
        AuthUser user = this.identityProviderUseCases.findByEmail(email);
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
        AuthUser user = this.identityProviderUseCases.findByUsername(username).orElse(null);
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
            @Parameter(description = "Custom attribute query in the format key:value", example = "phoneNumber:54750526")
                    @PathVariable("query")
                    String query) {
        List<AuthUser> user = this.identityProviderUseCases.findByCustomAttribute(query);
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
        List<AuthUser> users = this.identityProviderUseCases.findByRole(role);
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
        List<AuthUser> users = this.identityProviderUseCases.findByGroup(group);
        return new ResponseEntity<>(dtoMapper.toUserDtoList(users), HttpStatus.OK);
    }

    /**
     * Creates a new user.
     *
     * @param userRequestDto the user request data
     * @return the created user
     */
    @PostMapping("/create/users")
    public ResponseEntity<UserDto> createUser(@RequestBody @Valid UserRequestDto userRequestDto) {
        AuthUser authUser = dtoMapper.toAuthUser(userRequestDto);
        authUser = this.identityProviderUseCases.createUser(authUser);
        return new ResponseEntity<>(dtoMapper.toUserDto(authUser), HttpStatus.OK);
    }

    @PostMapping("/create/admins")
    public ResponseEntity<UserDto> createAdmin(@RequestBody @Valid UserRequestDto userRequestDto) {
        AuthUser authUser = dtoMapper.toAuthUser(userRequestDto);
        authUser = this.identityProviderUseCases.createAdmin(authUser);
        return new ResponseEntity<>(dtoMapper.toUserDto(authUser), HttpStatus.OK);
    }

    @PostMapping("/create/partners")
    public ResponseEntity<UserDto> createPartner(@RequestBody @Valid PartnerRequestDto partnerRequestDto) {
        AuthUser authUser = dtoMapper.toAuthUser(partnerRequestDto);
        authUser = this.identityProviderUseCases.createPartner(authUser);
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
        authUser = this.identityProviderUseCases.update(authUser);
        return new ResponseEntity<>(dtoMapper.toUserDto(authUser), HttpStatus.OK);
    }

    @PutMapping("/me/locale/{locale}")
    public ResponseEntity<UserDto> updateLocale(@PathVariable Locale locale) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        AuthUser authUser = this.identityProviderUseCases.updateLocale(
                authentication.getName(), authentication.getAuthorities(), locale);
        return new ResponseEntity<>(dtoMapper.toUserDto(authUser), HttpStatus.OK);
    }

    /**
     * Retrieves all users with specified roles.
     *
     * @return the list of users
     */
    @GetMapping("/all")
    public ResponseEntity<CustomPage<UserDto>> getAll(
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "") String search,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "id", required = false) String sort,
            @RequestParam(defaultValue = "ASC") String sortDirection,
            @RequestParam(required = false) Role role) {

        Pageable pageable = PaginationUtils.createPageable(page, size, sort, sortDirection);

        Page<AuthUser> users = this.identityProviderUseCases.findAll(List.of(String.valueOf(role)), search, pageable);
        CustomPage<UserDto> userspage = PageMapper.toCustomPage(users.map(dtoMapper::toUserDto));
        return new ResponseEntity<>(userspage, HttpStatus.OK);
    }

    /**
     * Enables a user's active status.
     *
     * @param userId The ID of the user to enable.
     * @return The user with the enabled status.
     */
    @PutMapping("/enable/{userId}")
    public ResponseEntity<UserDto> enableUser(@PathVariable String userId) {
        AuthUser user = this.identityProviderUseCases.enableUser(userId);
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
        AuthUser user = this.identityProviderUseCases.disableUser(userId);
        return new ResponseEntity<>(dtoMapper.toUserDto(user), HttpStatus.OK);
    }

    /** toggle a user's active status. */
    @PutMapping("/toggle/{userId}")
    public ResponseEntity<UserDto> toggleUserStatus(@PathVariable String userId) {
        AuthUser user = this.identityProviderUseCases.toggleUserStatus(userId);
        return new ResponseEntity<>(dtoMapper.toUserDto(user), HttpStatus.OK);
    }

    /**
     * Deletes a user.
     *
     * @param userId the user ID
     */
    @DeleteMapping
    public void delete(String userId) {
        identityProviderUseCases.deleteById(userId);
    }
}
