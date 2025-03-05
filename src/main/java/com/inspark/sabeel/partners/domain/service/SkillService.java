package com.inspark.sabeel.partners.domain.service;

import com.inspark.sabeel.exception.NotFoundException;
import com.inspark.sabeel.partners.domain.model.Skill;
import com.inspark.sabeel.partners.domain.port.input.SkillUseCase;
import com.inspark.sabeel.partners.domain.port.output.Skills;
import com.inspark.sabeel.shared.annotation.DomainService;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@DomainService
@RequiredArgsConstructor
public class SkillService implements SkillUseCase {
    private final Skills skills;

    @Override
    public Skill create(Skill skill) {
        return skills.create(skill);
    }

    @Override
    public List<Skill> batchCreate(List<Skill> skills) {
        return this.skills.create(skills);
    }

    @Override
    public Skill update(Skill skill) {
        return skills.update(skill);
    }

    @Override
    public Skill findById(UUID id) {
        return skills.findById(id)
                .orElseThrow(() -> new NotFoundException(NotFoundException.NotFoundExceptionType.SKILL_NOT_FOUND));
    }

    @Override
    public List<Skill> findAll() {
        return skills.findAll();
    }

    @Override
    public Page<Skill> findAllPaginated(String search, Pageable pageable) {
        return skills.findAllPaginated(search, pageable);
    }

    @Override
    public void deleteById(UUID id) {
        skills.deleteById(id);
    }

    @Override
    public void deleteAll() {
        skills.deleteAll();
    }
}
