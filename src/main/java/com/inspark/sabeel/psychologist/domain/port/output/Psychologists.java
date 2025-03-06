package com.inspark.sabeel.psychologist.domain.port.output;

import com.inspark.sabeel.psychologist.domain.model.Psychologist;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface Psychologists {
    Psychologist create(Psychologist psychologist);

    Psychologist update(Psychologist psychologist);

    Optional<Psychologist> findById(UUID id);

    void deleteById(UUID id);

    List<Psychologist> findAll();

    List<Psychologist> batchCreate(List<Psychologist> psychologists);

    Page<Psychologist> findAll(Pageable pageable, String search);
}
