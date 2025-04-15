package com.inspark.sabeel.auth.domain.service;

import static com.inspark.sabeel.codegenerator.domain.enums.PinCodeStatus.USED;

import com.inspark.sabeel.auth.domain.enums.Locale;
import com.inspark.sabeel.auth.domain.enums.SyncActions;
import com.inspark.sabeel.auth.infra.dto.request.KcSyncRequest;
import com.inspark.sabeel.codegenerator.infrastructure.entity.CodeEntity;
import com.inspark.sabeel.codegenerator.infrastructure.repository.CodeRepository;
import com.inspark.sabeel.exception.ExistsException;
import com.inspark.sabeel.users.infrastructure.entity.UserEntity;
import com.inspark.sabeel.users.infrastructure.repository.UserRepository;
import java.time.LocalDateTime;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class KcSyncService {

    private static final Locale DEFAULT_LOCALE = Locale.ar;
    private final UserRepository userRepository;
    private final CodeRepository codeRepository;

    public Boolean syncUser(KcSyncRequest request) {

        if (request.action().equals(SyncActions.DELETE_ACCOUNT)) {
            userRepository.deleteById(UUID.fromString(request.id()));
            return true;
        }

        if (request.action().equals(SyncActions.REGISTER)) {

            userRepository.findById(UUID.fromString(request.id())).ifPresent(user -> {
                throw new ExistsException(ExistsException.ExistsExceptionType.USER_ALREADY_EXISTS);
            });
            UserEntity newUser = UserEntity.builder()
                    .id(UUID.fromString(request.id()))
                    .email(request.email())
                    .firstName(request.firstName())
                    .lastName(request.lastName())
                    .username(request.username())
                    .locale(DEFAULT_LOCALE)
                    .phoneNumber(request.phoneNumber())
                    .build();
            if (request.profilePicture() != null) {
                newUser.setProfilePicture(request.profilePicture());
            }
            userRepository.save(newUser);

            if (request.pincode() != null) {
                CodeEntity codeEntity =
                        codeRepository.findByCode(request.pincode()).orElse(null);

                if (codeEntity != null) {
                    codeEntity.setUserId(newUser.getId());
                    codeEntity.setStatus(USED);
                    codeEntity.setActivatedAt(LocalDateTime.now());
                    codeEntity.setExpirationDate(
                            LocalDateTime.now().plusMonths(codeEntity.getValidityPeriodInMonths()));
                    codeRepository.save(codeEntity);
                }
            }
        }

        return true;
    }
}
