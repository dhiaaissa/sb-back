package com.inspark.sabeel.profilling.infrastructure.adapter.persistance;

import com.inspark.sabeel.profilling.domain.model.UserConstraint;
import com.inspark.sabeel.profilling.domain.port.output.UserConstraints;
import com.inspark.sabeel.profilling.infrastructure.entity.UserConstraintEntity;
import com.inspark.sabeel.profilling.infrastructure.mapper.UserProfileMapper;
import com.inspark.sabeel.profilling.infrastructure.repository.UserConstraintRepository;
import java.util.Optional;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserConstraintJpaAdapter implements UserConstraints {

    private final UserConstraintRepository userConstraintRepository;
    private final UserProfileMapper userProfileMapper;

    @Override
    public UserConstraint save(UserConstraint userConstraints, UUID userId) {
        UserConstraintEntity oldUserConstraint =
                userConstraintRepository.findByUserId(userId).orElse(null);

        UserConstraintEntity newUserConstraint = userProfileMapper.toUserConstraintEntity(userConstraints);

        if (oldUserConstraint != null) {
            UserConstraintEntity updatedUserConstraint =
                    userProfileMapper.partialUpdateUserConstraint(newUserConstraint, oldUserConstraint);
            return userProfileMapper.toUserConstraint(userConstraintRepository.save(updatedUserConstraint));
        }

        return userProfileMapper.toUserConstraint(userConstraintRepository.save(newUserConstraint));
    }

    @Override
    public UserConstraint getByUserId(UUID userId) {
        return userConstraintRepository
                .findByUserId(userId)
                .map(userProfileMapper::toUserConstraint)
                .orElse(null);
    }

    @Override
    public Optional<UserConstraint> getById(UUID id) {
        return userConstraintRepository.findById(id).map(userProfileMapper::toUserConstraint);
    }

    @Override
    public void deleteById(UUID id) {
        userConstraintRepository.deleteById(id);
    }
}
