package com.inspark.sabeel.partners.domain.port.input;

import com.inspark.sabeel.partners.domain.model.Skill;
import java.util.List;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface SkillUseCase {
  Skill create(Skill skill);

  List<Skill> batchCreate(List<Skill> skills);

  Skill update(Skill skill);

  Skill findById(UUID id);

  List<Skill> findAll();

  Page<Skill> findAllPaginated(String criteria, Pageable pageable);

  void deleteById(UUID id);

  void deleteAll();
}
