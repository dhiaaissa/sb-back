package com.inspark.sabeel.profilling.infrastructure.adapter.persistance;

import com.inspark.sabeel.profilling.domain.model.Education;
import com.inspark.sabeel.profilling.domain.port.output.Educations;
import com.inspark.sabeel.profilling.infrastructure.entity.EducationEntity;
import com.inspark.sabeel.profilling.infrastructure.mapper.UserProfileMapper;
import com.inspark.sabeel.profilling.infrastructure.repository.EducationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class EducationJpaAdapter implements Educations {

    private final EducationRepository educationRepository;
    private final UserProfileMapper userProfileMapper;


    @Override
    public Education save(Education education) {
        EducationEntity educationEntity = userProfileMapper.toEducationEntity(education);
        return userProfileMapper.toEducation(educationRepository.save(educationEntity));
    }

    @Override
    public Education modify(Education education, UUID userId) {
        EducationEntity oldEducation = educationRepository.findByUserId(userId).orElse(null);
        if(oldEducation == null) {
            return save(education);
        }
        EducationEntity educationEntity = userProfileMapper.toEducationEntity(education);
        EducationEntity updatedEducationEntity = userProfileMapper.partialUpdateEducation(educationEntity, oldEducation);
        return userProfileMapper.toEducation(educationRepository.save(updatedEducationEntity));
    }

    @Override
    public Education getByUserId(UUID userId) {
        return educationRepository.findByUserId(userId).map(userProfileMapper::toEducation).orElse(null);
    }

    @Override
    public Optional<Education> getById(UUID id) {
        return educationRepository.findById(id).map(userProfileMapper::toEducation);
    }

    @Override
    public void deleteById(UUID id) {
        educationRepository.deleteById(id);
    }

}
