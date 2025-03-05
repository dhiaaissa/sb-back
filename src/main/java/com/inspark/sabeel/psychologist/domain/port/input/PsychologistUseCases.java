package com.inspark.sabeel.psychologist.domain.port.input;

import com.inspark.sabeel.psychologist.domain.model.Psychologist;
import java.util.List;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface PsychologistUseCases {
    Psychologist create(Psychologist psychologist);

    Psychologist update(Psychologist psychologist);

    Psychologist findById(UUID id);

    void deleteById(UUID id);

    List<Psychologist> findAll();

    Page<Psychologist> findAll(Pageable pageable, String search);

    List<Psychologist> batchCreate(List<Psychologist> psychologists);
}
