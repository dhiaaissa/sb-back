package com.inspark.sabeel.partners.domain.port.output;

import com.inspark.sabeel.partners.domain.model.Skill;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface Skills {
    Skill create(Skill skill);

    List<Skill> create(List<Skill> skills);

    Skill update(Skill skill);

    Optional<Skill> findById(UUID id);

    List<Skill> findAll();

    Page<Skill> findAllPaginated(String search, Pageable pageable);

    void incrementProfileUsageCount(List<Skill> skills);

    void deleteById(UUID id);

    void deleteAll();
}
