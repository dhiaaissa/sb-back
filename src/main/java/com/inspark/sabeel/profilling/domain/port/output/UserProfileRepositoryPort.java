package com.inspark.sabeel.profilling.domain.port.output;

import com.inspark.sabeel.profilling.domain.model.Education;
import com.inspark.sabeel.profilling.domain.model.Training;
import com.inspark.sabeel.profilling.domain.model.UserConstraints;
import com.inspark.sabeel.profilling.domain.model.WorkExperience;

import java.util.List;

public interface UserProfileRepositoryPort {
    Education saveEducation(List<Education> education);

    Training saveTraining(List<Training> training);

    UserConstraints saveUserConstraint(UserConstraints userConstraint);

    WorkExperience saveWorkExperience(List<WorkExperience> workExperience);
}
