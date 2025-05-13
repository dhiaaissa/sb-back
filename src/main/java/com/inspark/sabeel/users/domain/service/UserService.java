package com.inspark.sabeel.users.domain.service;

import com.inspark.sabeel.auth.domain.model.AuthUser;
import com.inspark.sabeel.auth.domain.service.IdentityProviderService;
import com.inspark.sabeel.cloudstorage.domain.model.Blob;
import com.inspark.sabeel.cloudstorage.domain.service.CloudStorage;
import com.inspark.sabeel.exception.ForbiddenException;
import com.inspark.sabeel.exception.NotFoundException;
import com.inspark.sabeel.gamification.domain.constant.EarnedPoints;
import com.inspark.sabeel.gamification.domain.model.Points;
import com.inspark.sabeel.gamification.domain.port.input.PointsUseCase;
import com.inspark.sabeel.gamification.domain.port.output.PointsRepositoryPort;
import com.inspark.sabeel.partners.domain.enums.ResourceType;
import com.inspark.sabeel.partners.domain.model.FinancialSupport;
import com.inspark.sabeel.partners.domain.model.SocialSupport;
import com.inspark.sabeel.partners.infrastructure.mapper.ResourceMapper;
import com.inspark.sabeel.partners.infrastructure.repository.resources.FinancialSupportRepository;
import com.inspark.sabeel.profilling.domain.model.Education;
import com.inspark.sabeel.profilling.domain.model.WorkExperience;
import com.inspark.sabeel.profilling.domain.port.output.EducationPort;
import com.inspark.sabeel.profilling.domain.port.output.WorkExperiencePort;
import com.inspark.sabeel.shared.annotation.DomainService;
import com.inspark.sabeel.users.domain.enums.MaritalState;
import com.inspark.sabeel.users.domain.enums.NotificationPreference;
import com.inspark.sabeel.users.domain.model.User;
import com.inspark.sabeel.users.domain.model.UserMetaData;
import com.inspark.sabeel.users.domain.port.input.UserUseCases;
import com.inspark.sabeel.users.domain.port.output.Users;
import com.inspark.sabeel.users.infrastructure.dto.request.UpdateProfileRequest;
import com.inspark.sabeel.users.infrastructure.dto.request.UploadProfileRequest;
import com.inspark.sabeel.users.infrastructure.mapper.UserMapper;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.web.multipart.MultipartFile;

@DomainService
@RequiredArgsConstructor
public class UserService implements UserUseCases {

  private final Users users;
  private final CloudStorage cloudStorage;
  private final IdentityProviderService identityProviderService;
  private final EducationPort educationPort;
  private final WorkExperiencePort workExperiencePort;
  private final UserMapper userMapper;
  private final PointsUseCase pointsUseCase;
  private final PointsRepositoryPort pointsRepositoryPort;
  private final FinancialSupportRepository financialSupportRepository;
  private final ResourceMapper resourceMapper;

  @Override
  public User findById(UUID id) {
    return users
        .findById(id)
        .orElseThrow(
            () -> new NotFoundException(NotFoundException.NotFoundExceptionType.USER_NOT_FOUND));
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

    // Update user information
    user.setDateOfBirth(uploadProfileRequest.dateOfBirth());
    user.setMaritalStatus(MaritalState.valueOf(uploadProfileRequest.maritalStatus().name()));
    user.setSecondaryPhoneNumber(uploadProfileRequest.secondaryPhoneNumber());
    user.setGender(uploadProfileRequest.gender());
    user.setVillageName(uploadProfileRequest.villageName());
    user.setLocation(uploadProfileRequest.location());

    Points points =
        pointsRepositoryPort
            .findPointsByUserId(user.getId())
            .orElseGet(() -> pointsUseCase.initializeNewPoints(user));

    points.setProfileCompletionPoints(EarnedPoints.POINTS_PER_STEP);
    points.setTotalPoints(points.getTotalPoints() + EarnedPoints.POINTS_PER_STEP);

    pointsUseCase.updateProfileCompletionPoints(user.getId(), 100);

    // Update and return the user
    return users.update(user);
  }

  @Override
  public User findCurrentUser(UUID id) {
    Education education = educationPort.getByUserId(id);
    WorkExperience workExperience = workExperiencePort.getByUserId(id);
    //    UserTraining userTraining = userTrainings.getByUserId(id);
    //    UserConstraint userConstraint = userConstraints.getByUserId(id);

    User baseUser =
        users
            .findById(id)
            .orElseThrow(
                () ->
                    new NotFoundException(NotFoundException.NotFoundExceptionType.USER_NOT_FOUND));

    List<String> filledFields = new ArrayList<>();
    List<String> missingFields = new ArrayList<>();

    int totalCriteria = 7;
    int filledCount = 0;

    // Check education.
    if (education != null && education.getTypeOfEducation() != null) {
      filledFields.add("education");
      filledCount++;
    } else {
      missingFields.add("education");
    }

    // Check training.
    //    if (userTraining != null
    //        && Boolean.TRUE.equals(userTraining.getHasTraining())
    //        && userTraining.getTrainingName() != null) {
    //      filledFields.add("training");
    //      filledCount++;
    //    } else {
    //      missingFields.add("training");
    //    }

    // Check work experience.
    if (workExperience != null
        && Boolean.TRUE.equals(workExperience.getHasWorkExperience())
        && workExperience.getWorkCategory() != null) {
      filledFields.add("workExperience");
      filledCount++;
    } else {
      missingFields.add("workExperience");
    }

    // Check constraints.
    //    if (userConstraint != null && userConstraint.getConstraintsType() != null) {
    //      filledFields.add("constraint");
    //      filledCount++;
    //    } else {
    //      missingFields.add("constraint");
    //    }

    // Check each profile field individually.
    if (baseUser.getGender() != null) {
      filledFields.add("gender");
      filledCount++;
    } else {
      missingFields.add("gender");
    }

    if (baseUser.getLocation() != null) {
      filledFields.add("location");
      filledCount++;
    } else {
      missingFields.add("location");
    }

    if (baseUser.getDateOfBirth() != null) {
      filledFields.add("dateOfBirth");
      filledCount++;
    } else {
      missingFields.add("dateOfBirth");
    }

    if (baseUser.getMaritalStatus() != null) {
      filledFields.add("maritalStatus");
      filledCount++;
    } else {
      missingFields.add("maritalStatus");
    }

    if (baseUser.getVillageName() != null) {
      filledFields.add("villageName");
      filledCount++;
    } else {
      missingFields.add("villageName");
    }

    // Compute progress as a percentage.
    double profilingProgress = (filledCount * 100.0) / totalCriteria;
    profilingProgress = Math.round(profilingProgress * 100.0) / 100.0;

    UserMetaData userMetaData = userMapper.toUserMetaData(baseUser);
    userMetaData.setFilledFields(filledFields);
    userMetaData.setProfilingProgress(profilingProgress);
    userMetaData.setMissingFields(missingFields);
    return userMetaData;
  }



}
