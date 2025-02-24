package com.inspark.sabeel.profilling.domain.port.input;

import com.inspark.sabeel.profilling.domain.model.Education;
import com.inspark.sabeel.profilling.domain.model.Training;
import com.inspark.sabeel.profilling.domain.model.UserConstraints;
import com.inspark.sabeel.profilling.domain.model.WorkExperience;

import java.util.List;
import java.util.UUID;

public interface UserProfileUseCases {

    List<Education> saveEducations(List<Education> educations, UUID userId);

    List<Training> saveTrainings(List<Training> trainings, UUID userId);

    UserConstraints saveUserConstraints(UserConstraints userConstraints, UUID userId);

    List<WorkExperience> saveWorkExperiences(List<WorkExperience> workExperiences, UUID userId);

    List<Education> modifyEducations(List<Education> educations, UUID userId);

    List<Training> modifyTrainings(List<Training> trainings, UUID userId);

    UserConstraints modifyUserConstraints(UserConstraints userConstraints, UUID userId);

    List<WorkExperience> modifyWorkExperiences(List<WorkExperience> workExperiences, UUID userId);
}