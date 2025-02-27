package com.inspark.sabeel.profilling.domain.port.output;

import com.inspark.sabeel.profilling.domain.model.UserConstraint;

import java.util.Optional;
import java.util.UUID;

public interface UserConstraints {
    UserConstraint save(UserConstraint userConstraints);

    UserConstraint modify(UserConstraint userConstraints, UUID userId);

    UserConstraint getByUserId(UUID userId);

    Optional<UserConstraint> getById(UUID id);

    void deleteById(UUID id);
}
