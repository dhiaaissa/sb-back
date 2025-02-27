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
        WorkExperienceEntity oldWorkExperience = workExperienceRepository.findByUserId(userId).orElse(null);
        if (oldWorkExperience == null) {
            return save(workExperience);
        }
        WorkExperienceEntity newWorkExperience = userProfileMapper.toWorkExperienceEntity(workExperience);
        WorkExperienceEntity updatedWorkExperience = userProfileMapper.partialUpdateWorkExperience(newWorkExperience, oldWorkExperience);
        return userProfileMapper.toWorkExperience(workExperienceRepository.save(updatedWorkExperience));
    }

    @Override
    public WorkExperience getByUserId(UUID userId) {
        return workExperienceRepository.findByUserId(userId).map(userProfileMapper::toWorkExperience).orElse(null);
    }

    @Override
    public Optional<WorkExperience> getById(UUID id) {
        return workExperienceRepository.findById(id).map(userProfileMapper::toWorkExperience);
    }

    @Override
    public void deleteById(UUID id) {
        workExperienceRepository.deleteById(id);
    }
}
