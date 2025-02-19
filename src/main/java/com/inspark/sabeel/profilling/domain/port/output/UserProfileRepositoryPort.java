package com.inspark.sabeel.profilling.domain.port.output;

import com.inspark.sabeel.profilling.domain.model.Education;
import com.inspark.sabeel.profilling.domain.model.Training;
import com.inspark.sabeel.profilling.domain.model.UserConstraints;
import com.inspark.sabeel.profilling.domain.model.WorkExperience;

import java.util.List;

public interface UserProfileRepositoryPort {
    void saveEducation(List<Education> education);

    void saveTraining(List<Training> training);

    void saveUserConstraint(UserConstraints userConstraint);

    void saveWorkExperience(List<WorkExperience> workExperience);
}
