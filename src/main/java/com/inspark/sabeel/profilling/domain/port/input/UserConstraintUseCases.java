package com.inspark.sabeel.profilling.domain.port.input;

import com.inspark.sabeel.profilling.domain.model.UserConstraint;

import java.util.UUID;

public interface UserConstraintUseCases {
    UserConstraint save(UserConstraint userConstraints);

    UserConstraint modify(UserConstraint userConstraints, UUID userId);

    UserConstraint getByUserId(UUID userId);

    UserConstraint getById(UUID id);

    void delete(UUID id);
}
