package com.inspark.sabeel.profilling.domain.port.output;

import com.inspark.sabeel.profilling.domain.model.Education;
import com.inspark.sabeel.profilling.domain.model.Training;
import com.inspark.sabeel.profilling.domain.model.UserConstraints;
import com.inspark.sabeel.profilling.domain.model.WorkExperience;

import java.util.List;
import java.util.UUID;

public interface UserProfileRepositoryPort {
    List<Education> saveEducation(List<Education> education);

    List<Training> saveTraining(List<Training> training);

    UserConstraints saveUserConstraint(UserConstraints userConstraint);

    List<WorkExperience> saveWorkExperience(List<WorkExperience> workExperience);

    List<Education> getEducationsByUserId(UUID userId);

    List<Training> getTrainingsByUserId(UUID userId);

    UserConstraints getUserConstraintsByUserId(UUID userId);

    List<WorkExperience> getWorkExperiencesByUserId(UUID userId);
}