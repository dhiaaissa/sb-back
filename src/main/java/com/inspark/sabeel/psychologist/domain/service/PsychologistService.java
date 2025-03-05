package com.inspark.sabeel.psychologist.domain.service;

import com.inspark.sabeel.exception.NotFoundException;
import com.inspark.sabeel.psychologist.domain.model.Psychologist;
import com.inspark.sabeel.psychologist.domain.port.input.PsychologistUseCases;
import com.inspark.sabeel.psychologist.domain.port.output.Psychologists;
import com.inspark.sabeel.shared.annotation.DomainService;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@DomainService
@RequiredArgsConstructor
public class PsychologistService implements PsychologistUseCases {

    private final Psychologists psychologists;

    @Override
    public Psychologist create(Psychologist psychologist) {
        return psychologists.create(psychologist);
    }

    @Override
    public Psychologist update(Psychologist psychologist) {
        return psychologists.update(psychologist);
    }

    @Override
    public Psychologist findById(UUID id) {
        return psychologists
                .findById(id)
                .orElseThrow(
                        () -> new NotFoundException(NotFoundException.NotFoundExceptionType.PSYCHOLOGIST_NOT_FOUND));
    }

    @Override
    public void deleteById(UUID id) {
        psychologists.deleteById(id);
    }

    @Override
    public List<Psychologist> findAll() {
        return psychologists.findAll();
    }

    @Override
    public Page<Psychologist> findAll(Pageable pageable, String search) {
        return psychologists.findAll(pageable, search);
    }

    @Override
    public List<Psychologist> batchCreate(List<Psychologist> psychologists) {
        return this.psychologists.batchCreate(psychologists);
    }
}
