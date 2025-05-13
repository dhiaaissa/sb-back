package com.inspark.sabeel.users.infrastructure.adapter.persistence;

import com.inspark.sabeel.auth.domain.enums.Locale;
import com.inspark.sabeel.auth.domain.model.AuthUser;
import com.inspark.sabeel.exception.ConflictException;
import com.inspark.sabeel.exception.NotFoundException;
import com.inspark.sabeel.partners.domain.model.FinancialSupport;
import com.inspark.sabeel.partners.domain.model.PsychologicalSupport;
import com.inspark.sabeel.partners.domain.model.SocialSupport;
import com.inspark.sabeel.partners.infrastructure.entity.FinancialSupportEntity;
import com.inspark.sabeel.partners.infrastructure.entity.PsychologicalSupportEntity;
import com.inspark.sabeel.partners.infrastructure.entity.SocialSupportEntity;
import com.inspark.sabeel.partners.infrastructure.mapper.ResourceMapper;
import com.inspark.sabeel.partners.infrastructure.repository.resources.FinancialSupportRepository;
import com.inspark.sabeel.partners.infrastructure.repository.resources.PsychologicalSupportRepository;
import com.inspark.sabeel.partners.infrastructure.repository.resources.SocialSupportRepository;
import com.inspark.sabeel.shared.annotation.PersistenceAdapter;
import com.inspark.sabeel.users.domain.enums.NotificationPreference;
import com.inspark.sabeel.users.domain.model.User;
import com.inspark.sabeel.users.domain.port.output.Users;
import com.inspark.sabeel.users.infrastructure.dto.request.UpdateProfileRequest;
import com.inspark.sabeel.users.infrastructure.entity.AdminEntity;
import com.inspark.sabeel.users.infrastructure.entity.UserEntity;
import com.inspark.sabeel.users.infrastructure.mapper.UserMapper;
import com.inspark.sabeel.users.infrastructure.repository.AdminRepository;
import com.inspark.sabeel.users.infrastructure.repository.UserRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.hibernate.StaleObjectStateException;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.transaction.annotation.Transactional;

@PersistenceAdapter
@RequiredArgsConstructor
@Transactional
public class UserJpaAdapter implements Users {

    private final UserRepository userRepository;
    private final AdminRepository adminRepository;
    private final UserMapper userMapper;
	private final FinancialSupportRepository financialSupportRepository;
	private final SocialSupportRepository socialSupportRepository;
	private final PsychologicalSupportRepository psychologicalSupportRepository;
	private final ResourceMapper resourceMapper;

    @Override
    @Transactional
    public Optional<User> findById(UUID id) {
        UserEntity userEntity = userRepository
                .findById(id)
                .orElseThrow(() -> new NotFoundException(NotFoundException.NotFoundExceptionType.USER_NOT_FOUND));

        return Optional.of(userMapper.toUser(userEntity));
    }

    @Override
    public void createFromAuthUser(AuthUser user) {
        UserEntity userEntity = userMapper.toUserFromAuthUsedr(user);
        userRepository.save(userEntity);
    }

    @Override
    public void createAdminFromAuthUser(AuthUser user) {
        AdminEntity adminEntity = userMapper.toAdminFromAuthUsedr(user);
        adminRepository.save(adminEntity);
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email).map(userMapper::toUser);
    }

    @Override
    public void deleteById(UUID id) {
        userRepository.deleteById(id);
    }

    @Override
    public User update(User user) {
        try {
            UserEntity userEntity = userMapper.toUserEntity(user);
            var savedUser = userRepository.save(userEntity);

            return userMapper.toUser(savedUser);
        } catch (ObjectOptimisticLockingFailureException | StaleObjectStateException ex) {
            throw new ConflictException(ConflictException.ConflictExceptionType.CONFLICT_LOCK_VERSION);
        }
    }

    @Override
    public User updateProfile(UpdateProfileRequest updateProfileRequest) {
        try {
            UserEntity existingUser = userRepository
                    .findById(updateProfileRequest.id())
                    .orElseThrow(() -> new NotFoundException(NotFoundException.NotFoundExceptionType.USER_NOT_FOUND));
            UserEntity user = userMapper.updateUserFromProfileUpdateRequest(updateProfileRequest, existingUser);
            var savedUser = userRepository.save(user);
            return userMapper.toUser(savedUser);
        } catch (ObjectOptimisticLockingFailureException | StaleObjectStateException ex) {
            throw new ConflictException(ConflictException.ConflictExceptionType.CONFLICT_LOCK_VERSION);
        }
    }

    @Override
    public void updateNotificationPreference(UUID id, User user, NotificationPreference notificationPreference) {
        user.setNotificationPreference(notificationPreference);
        this.update(user);
    }

    @Override
    public void updateLocale(String id, Locale locale) {
        UserEntity userEntity = userRepository
                .findById(UUID.fromString(id))
                .orElseThrow(() -> new NotFoundException(NotFoundException.NotFoundExceptionType.USER_NOT_FOUND));
        userEntity.setLocale(locale);
        userRepository.save(userEntity);
    }

    @Override
    public void updateAdminLocale(String id, Locale locale) {
        AdminEntity adminEntity = adminRepository
                .findById(UUID.fromString(id))
                .orElseThrow(() -> new NotFoundException(NotFoundException.NotFoundExceptionType.USER_NOT_FOUND));
        adminEntity.setLocale(locale);
        adminRepository.save(adminEntity);
    }

}
