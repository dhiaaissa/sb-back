package com.inspark.sabeel.profilling.infrastructure.adapter.persistance;

import com.inspark.sabeel.profilling.domain.model.UserConstraint;
import com.inspark.sabeel.profilling.domain.port.output.UserConstraints;
import com.inspark.sabeel.profilling.infrastructure.entity.UserConstraintEntity;
import com.inspark.sabeel.profilling.infrastructure.mapper.UserProfileMapper;
import com.inspark.sabeel.profilling.infrastructure.repository.UserConstraintRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserConstraintJpaAdapter implements UserConstraints {

    private final UserConstraintRepository userConstraintRepository;
    private final UserProfileMapper userProfileMapper;

    @Override
    public UserConstraint save(UserConstraint userConstraints) {
        UserConstraintEntity userConstraintEntity = userProfileMapper.toUserConstraintEntity(userConstraints);
        return userProfileMapper.toUserConstraint(userConstraintRepository.save(userConstraintEntity));
    }

    @Override
    public UserConstraint modify(UserConstraint userConstraints, UUID userId) {
        UserConstraintEntity oldUserConstraint = userConstraintRepository.findByUserId(userId).orElseThrow(null);
        oldUserConstraint.setConstraintsType(userConstraints.getConstraintsType());
        oldUserConstraint.setAvailabilityType(userConstraints.getAvailabilityType());
        return userProfileMapper.toUserConstraint(userConstraintRepository.save(oldUserConstraint));
    }

    @Override
    public UserConstraint getByUserId(UUID userId) {
        return userConstraintRepository.findByUserId(userId).map(userProfileMapper::toUserConstraint).orElseThrow(null);
    }

    @Override
    public Optional<UserConstraint> getById(UUID id) {
        return userConstraintRepository.findById(id).map(userProfileMapper::toUserConstraint);
    }

    @Override
    public void delete(UUID id) {
        userConstraintRepository.deleteById(id);
    }
}
