package com.inspark.sabeel.profilling.domain.service;

import com.inspark.sabeel.exception.NotFoundException;
import com.inspark.sabeel.profilling.domain.model.UserConstraint;
import com.inspark.sabeel.profilling.domain.port.input.UserConstraintUseCases;
import com.inspark.sabeel.profilling.domain.port.output.UserConstraints;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserConstraintService implements UserConstraintUseCases {

    private final UserConstraints userConstraints;

    @Override
    public UserConstraint save(UserConstraint userConstraint) {
        return userConstraints.save(userConstraint);
    }

    @Override
    public UserConstraint modify(UserConstraint userConstraint, UUID userId) {
        return userConstraints.modify(userConstraint, userId);
    }

    @Override
    public UserConstraint getByUserId(UUID userId) {
        return userConstraints.getByUserId(userId);
    }

    @Override
    public UserConstraint getById(UUID id) {
        return userConstraints.getById(id).orElseThrow(
                () ->
                        new NotFoundException(
                                NotFoundException.NotFoundExceptionType.USER_CONSTRAINT_NOT_FOUND)
        );
    }

    @Override
    public void deleteById(UUID id) {
        this.getById(id);
        userConstraints.deleteById(id);
    }
}
