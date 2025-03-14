package com.inspark.sabeel.users.domain.service;

import com.inspark.sabeel.auth.domain.model.AuthUser;
import com.inspark.sabeel.auth.domain.service.IdentityProviderService;
import com.inspark.sabeel.cloudstorage.domain.model.Blob;
import com.inspark.sabeel.cloudstorage.domain.service.CloudStorage;
import com.inspark.sabeel.exception.ForbiddenException;
import com.inspark.sabeel.exception.NotFoundException;
import com.inspark.sabeel.shared.annotation.DomainService;
import com.inspark.sabeel.users.domain.enums.MaritalState;
import com.inspark.sabeel.users.domain.enums.NotificationPreference;
import com.inspark.sabeel.users.domain.model.User;
import com.inspark.sabeel.users.domain.port.input.UserUseCases;
import com.inspark.sabeel.users.domain.port.output.Users;
import com.inspark.sabeel.users.infrastructure.dto.request.UpdateProfileRequest;
import com.inspark.sabeel.users.infrastructure.dto.request.UploadProfileRequest;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.web.multipart.MultipartFile;

@DomainService
@RequiredArgsConstructor
public class UserService implements UserUseCases {

    private final Users users;
    private final CloudStorage cloudStorage;
    private final IdentityProviderService identityProviderService;

    @Override
    public User findById(UUID id) {
        return users.findById(id)
                .orElseThrow(() -> new NotFoundException(NotFoundException.NotFoundExceptionType.USER_NOT_FOUND));
    }

    @Override
    public User updateProfile(UUID id, UpdateProfileRequest updateProfileRequest) {
        if (!id.equals(updateProfileRequest.id())) {
            throw new ForbiddenException(ForbiddenException.ForbiddenExceptionType.ACTION_NOT_ALLOWED);
        }
        var updatedUser = users.updateProfile(updateProfileRequest);
        AuthUser authUser = new AuthUser();
        authUser.setId(id.toString());
        authUser.setFirstName(updateProfileRequest.firstName());
        authUser.setLastName(updateProfileRequest.lastName());
        authUser.setPhoneNumber(updateProfileRequest.phoneNumber());
        identityProviderService.update(authUser);
        return updatedUser;
    }

    @Override
    public Blob updateProfilePicture(UUID id, MultipartFile file) {
        User user = findById(id);
        Blob uploadFile = cloudStorage.uploadFile(file);
        String oldProfilePicture = user.getProfilePicture();
        try {
            user.setProfilePicture(uploadFile.url());
            users.update(user);
            if (oldProfilePicture != null) {
                cloudStorage.deleteFile(oldProfilePicture);
            }
            AuthUser authUser = new AuthUser();
            authUser.setId(id.toString());
            authUser.setProfilePicture(uploadFile.url());
            identityProviderService.update(authUser);
            return uploadFile;
        } catch (Exception e) {
            cloudStorage.deleteFile(uploadFile.url());
            throw e;
        }
    }

    @Override
    public Boolean deleteProfilePicture(UUID id) {
        try {
            User user = findById(id);
            cloudStorage.deleteFile(user.getProfilePicture());
            user.setProfilePicture(null);
            users.update(user);
            AuthUser authUser = new AuthUser();
            authUser.setId(id.toString());
            authUser.setProfilePicture(null);
            identityProviderService.update(authUser);
            return true;

        } catch (Exception e) {
            throw new ForbiddenException(ForbiddenException.ForbiddenExceptionType.ACTION_NOT_ALLOWED);
        }
    }

    @Override
    public void updateNotificationPreference(UUID id, NotificationPreference notificationPreference) {
        User user = findById(id);
        users.updateNotificationPreference(id, user, notificationPreference);
    }

    @Override
    public User uploadPersonalInformation(UUID id, UploadProfileRequest uploadProfileRequest) {
        User user = findById(id);
        if (!id.equals(uploadProfileRequest.id())) {
            throw new ForbiddenException(ForbiddenException.ForbiddenExceptionType.ACTION_NOT_ALLOWED);
        }
        user.setDateOfBirth(uploadProfileRequest.dateOfBirth());
        user.setMaritalStatus(
                MaritalState.valueOf(uploadProfileRequest.maritalStatus().name()));
        user.setSecondaryPhoneNumber(uploadProfileRequest.secondaryPhoneNumber());
        user.setGender(uploadProfileRequest.gender());
        user.setVillageName(uploadProfileRequest.villageName());
        user.setLocation(uploadProfileRequest.location());
        return users.update(user);
    }
}
