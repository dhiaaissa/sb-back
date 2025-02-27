package com.inspark.sabeel.profilling.domain.service;

import com.inspark.sabeel.exception.NotFoundException;
import com.inspark.sabeel.profilling.domain.model.Education;
import com.inspark.sabeel.profilling.domain.port.input.EducationUseCases;
import com.inspark.sabeel.profilling.domain.port.output.Educations;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class EducationService implements EducationUseCases {

    private final Educations educations;


    @Override
    public Education save(Education education) {
        return educations.save(education);
    }

    @Override
    public Education modify(Education education, UUID userId) {
        return educations.modify(education, userId);
    }

    @Override
    public Education getByUserId(UUID userId) {
        return educations.getByUserId(userId);
    }

    @Override
    public Education getById(UUID id) {
        return educations.getById(id).orElseThrow(
                () ->
                        new NotFoundException(
                                NotFoundException.NotFoundExceptionType.EDUCATION_NOT_FOUND)
        );
    }

    @Override
    public void deleteById(UUID id) {
        this.getById(id);
        educations.deleteById(id);
    }


}
