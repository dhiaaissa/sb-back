package com.inspark.sabeel.psychologist.infrastructure.adapter.persistence;

import com.inspark.sabeel.exception.ConflictException;
import com.inspark.sabeel.exception.NotFoundException;
import com.inspark.sabeel.psychologist.domain.model.Psychologist;
import com.inspark.sabeel.psychologist.domain.port.output.Psychologists;
import com.inspark.sabeel.psychologist.infrastructure.adapter.specification.PsychologistSpecification;
import com.inspark.sabeel.psychologist.infrastructure.entity.PsychologistEntity;
import com.inspark.sabeel.psychologist.infrastructure.mapper.PsychologistMapper;
import com.inspark.sabeel.psychologist.infrastructure.repository.PsychologistRepository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.hibernate.StaleObjectStateException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PsychologistJpaAdapter implements Psychologists {

    private final PsychologistRepository psychologistRepository;
    private final PsychologistMapper mapper;

    @Override
    public Psychologist create(Psychologist psychologist) {
        PsychologistEntity psychologistEntity = mapper.toEntity(psychologist);
        return mapper.toModel(psychologistRepository.save(psychologistEntity));
    }

    @Override
    public Psychologist update(Psychologist psychologist) {
        try {
            PsychologistEntity psychologistEntity = psychologistRepository
                    .findById(psychologist.getId())
                    .orElseThrow(() ->
                            new NotFoundException(NotFoundException.NotFoundExceptionType.PSYCHOLOGIST_NOT_FOUND));
            psychologistEntity = mapper.partialUpdate(psychologist, psychologistEntity);
            return mapper.toModel(psychologistRepository.save(psychologistEntity));
        } catch (ObjectOptimisticLockingFailureException | StaleObjectStateException ex) {
            throw new ConflictException(ConflictException.ConflictExceptionType.CONFLICT_LOCK_VERSION);
        }
    }

    @Override
    public Optional<Psychologist> findById(UUID id) {
        return psychologistRepository.findById(id).map(mapper::toModel);
    }

    @Override
    public void deleteById(UUID id) {
        psychologistRepository.deleteById(id);
    }

    @Override
    public List<Psychologist> findAll() {
        return this.psychologistRepository.findAll().stream()
                .map(mapper::toModel)
                .toList();
    }

    @Override
    public List<Psychologist> batchCreate(List<Psychologist> psychologists) {
        return this.psychologistRepository
                .saveAll(psychologists.stream().map(mapper::toEntity).toList())
                .stream()
                .map(mapper::toModel)
                .toList();
    }

    @Override
    public Page<Psychologist> findAll(Pageable pageable, String search) {
        Specification<PsychologistEntity> spec = PsychologistSpecification.search(search);
        return psychologistRepository.findAll(spec, pageable).map(mapper::toModel);
    }
}
