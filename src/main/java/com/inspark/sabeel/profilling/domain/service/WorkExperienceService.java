package com.inspark.sabeel.profilling.domain.service;

import com.inspark.sabeel.exception.NotFoundException;
import com.inspark.sabeel.partners.domain.model.Skill;
import com.inspark.sabeel.partners.domain.port.output.Skills;
import com.inspark.sabeel.profilling.domain.model.WorkExperience;
import com.inspark.sabeel.profilling.domain.port.input.WorkExperienceUseCases;
import com.inspark.sabeel.profilling.domain.port.output.WorkExperiences;
import com.inspark.sabeel.users.domain.model.User;
import com.inspark.sabeel.users.domain.port.output.Users;
import java.util.Set;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class WorkExperienceService implements WorkExperienceUseCases {

    private final WorkExperiences workExperiences;
    private final Users users;
    private final Skills skills;

    @Override
    public WorkExperience save(WorkExperience workExperience, Set<Skill> skillsSet, UUID userId) {
        User user = users.findById(userId)
                .orElseThrow(() -> new NotFoundException(NotFoundException.NotFoundExceptionType.USER_NOT_FOUND));
        user.setSkills(skillsSet);
        skills.incrementProfileUsageCount(skillsSet.stream().toList());
        users.update(user);
        return workExperiences.save(workExperience, userId);
    }

    @Override
    public WorkExperience modify(WorkExperience workExperience, UUID userId) {
        return workExperiences.save(workExperience, userId);
    }

    @Override
    public WorkExperience getByUserId(UUID userId) {
        return workExperiences.getByUserId(userId);
    }

    @Override
    public WorkExperience getById(UUID id) {
        return workExperiences
                .getById(id)
                .orElseThrow(
                        () -> new NotFoundException(NotFoundException.NotFoundExceptionType.WORK_EXPERIENCE_NOT_FOUND));
    }

    @Override
    public void deleteById(UUID id) {
        this.getById(id);
        workExperiences.deleteById(id);
    }
}
