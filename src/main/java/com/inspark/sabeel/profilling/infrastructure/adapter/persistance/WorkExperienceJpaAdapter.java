package com.inspark.sabeel.profilling.infrastructure.adapter.persistance;

import com.inspark.sabeel.profilling.domain.model.WorkExperience;
import com.inspark.sabeel.profilling.domain.port.output.WorkExperiences;
import com.inspark.sabeel.profilling.infrastructure.entity.WorkExperienceEntity;
import com.inspark.sabeel.profilling.infrastructure.mapper.UserProfileMapper;
import com.inspark.sabeel.profilling.infrastructure.repository.WorkExperienceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class WorkExperienceJpaAdapter implements WorkExperiences {

    private final WorkExperienceRepository workExperienceRepository;
    private final UserProfileMapper userProfileMapper;

    @Override
    public WorkExperience save(WorkExperience workExperience) {
        WorkExperienceEntity workExperienceEntity = userProfileMapper.toWorkExperienceEntity(workExperience);
        return userProfileMapper.toWorkExperience(workExperienceRepository.save(workExperienceEntity));
    }

    @Override
    public WorkExperience modify(WorkExperience workExperience, UUID userId) {
        WorkExperienceEntity oldWorkExperience = workExperienceRepository.findByUserId(userId).orElseThrow(null);
        oldWorkExperience.setHasWorkExperience(workExperience.getHasWorkExperience());
        oldWorkExperience.setWorkCategory(workExperience.getWorkCategory());
        oldWorkExperience.setStartYear(workExperience.getStartYear());
        oldWorkExperience.setEndYear(workExperience.getEndYear());
        oldWorkExperience.setHasRelatedWorkTraining(workExperience.getHasRelatedWorkTraining());
        oldWorkExperience.setRelatedWorkTraining(workExperience.getRelatedWorkTraining());
        return userProfileMapper.toWorkExperience(workExperienceRepository.save(oldWorkExperience));
    }

    @Override
    public WorkExperience getByUserId(UUID userId) {
        return workExperienceRepository.findByUserId(userId).map(userProfileMapper::toWorkExperience).orElseThrow(null);
    }

    @Override
    public Optional<WorkExperience> getById(UUID id) {
        return workExperienceRepository.findById(id).map(userProfileMapper::toWorkExperience);
    }

    @Override
    public void delete(UUID id) {
        workExperienceRepository.deleteById(id);
    }
}
