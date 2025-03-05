package com.inspark.sabeel.partners.infrastructure.adapter.persistence;

import com.inspark.sabeel.exception.NotFoundException;
import com.inspark.sabeel.partners.domain.model.Skill;
import com.inspark.sabeel.partners.domain.port.output.Skills;
import com.inspark.sabeel.partners.infrastructure.adapter.specification.SkillsSpecification;
import com.inspark.sabeel.partners.infrastructure.entity.SkillEntity;
import com.inspark.sabeel.partners.infrastructure.mapper.SkillsMapper;
import com.inspark.sabeel.partners.infrastructure.repository.SkillsRepository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SkillsJpaAdapter implements Skills {

    private final SkillsRepository skillRepository;
    private final SkillsMapper mapper;

    @Override
    public Skill create(Skill skill) {
        return mapper.toModel(skillRepository.save(mapper.toEntity(skill)));
    }

    @Override
    public List<Skill> create(List<Skill> skills) {
        return mapper.toModelsFromEntities(skillRepository.saveAll(mapper.toEntities(skills)));
    }

    @Override
    public Skill update(Skill skill) {
        findById(skill.getId())
                .orElseThrow(() -> new NotFoundException(NotFoundException.NotFoundExceptionType.SKILL_NOT_FOUND));
        return mapper.toModel(skillRepository.save(mapper.toEntity(skill)));
    }

    @Override
    public Optional<Skill> findById(UUID id) {
        return skillRepository.findById(id).map(mapper::toModel);
    }

    @Override
    public List<Skill> findAll() {
        return mapper.toModelsFromEntities(skillRepository.findAll());
    }

    @Override
    public Page<Skill> findAllPaginated(String search, Pageable pageable) {
        Specification<SkillEntity> spec = SkillsSpecification.search(search);
        return this.skillRepository.findAll(spec, pageable).map(mapper::toModel);
    }

    @Override
    public void incrementProfileUsageCount(List<Skill> skills) {
        List<SkillEntity> skillEntities = mapper.toEntities(skills);
        skillEntities.forEach(skillEntity -> {
            skillEntity.setPopularityScore(skillEntity.calculatePopularityScore(skillEntity.getProfileUsageCount()));
            skillEntity.setProfileUsageCount(skillEntity.getProfileUsageCount() + 1);
        });

        skillRepository.saveAll(skillEntities);
    }

    @Override
    public void deleteById(UUID id) {
        findById(id).orElseThrow(() -> new NotFoundException(NotFoundException.NotFoundExceptionType.SKILL_NOT_FOUND));
        skillRepository.deleteById(id);
    }

    @Override
    public void deleteAll() {
        skillRepository.deleteAll();
    }
}
