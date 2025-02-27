package com.inspark.sabeel.profilling.domain.service;

import com.inspark.sabeel.exception.NotFoundException;
import com.inspark.sabeel.profilling.domain.model.WorkExperience;
import com.inspark.sabeel.profilling.domain.port.input.WorkExperienceUseCases;
import com.inspark.sabeel.profilling.domain.port.output.WorkExperiences;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class WorkExperienceService implements WorkExperienceUseCases {

    private final WorkExperiences workExperiences;

    @Override
    public WorkExperience save(WorkExperience workExperience) {
        return workExperiences.save(workExperience);
    }

    @Override
    public WorkExperience modify(WorkExperience workExperience, UUID userId) {
        return workExperiences.modify(workExperience, userId);
    }

    @Override
    public WorkExperience getByUserId(UUID userId) {
        return workExperiences.getByUserId(userId);
    }

    @Override
    public WorkExperience getById(UUID id) {
        return workExperiences.getById(id).orElseThrow(
                () ->
                        new NotFoundException(
                                NotFoundException.NotFoundExceptionType.WORK_EXPERIENCE_NOT_FOUND)
        );
    }

    @Override
    public void deleteById(UUID id) {
        this.getById(id);
        workExperiences.deleteById(id);
    }
}
