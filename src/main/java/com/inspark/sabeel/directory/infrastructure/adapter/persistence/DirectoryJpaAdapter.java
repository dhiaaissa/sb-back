package com.inspark.sabeel.directory.infrastructure.adapter.persistence;

import com.inspark.sabeel.directory.domain.enums.DirectoryType;
import com.inspark.sabeel.directory.domain.model.Directory;
import com.inspark.sabeel.directory.domain.port.output.Directories;
import com.inspark.sabeel.directory.infrastructure.adapter.specification.DirectorySpecification;
import com.inspark.sabeel.directory.infrastructure.entity.DirectoryEntity;
import com.inspark.sabeel.directory.infrastructure.mapper.DirectoryMapper;
import com.inspark.sabeel.directory.infrastructure.repository.DirectoryRepository;
import com.inspark.sabeel.exception.ConflictException;
import com.inspark.sabeel.exception.NotFoundException;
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
public class DirectoryJpaAdapter implements Directories {

    private final DirectoryRepository directoryRepository;
    private final DirectoryMapper mapper;

    @Override
    public Directory create(Directory directory) {
        DirectoryEntity directoryEntity = mapper.toEntity(directory);
        return mapper.toModel(directoryRepository.save(directoryEntity));
    }

    @Override
    public Directory update(Directory directory) {
        try {
            DirectoryEntity directoryEntity = directoryRepository
                    .findById(directory.getId())
                    .orElseThrow(() ->
                            new NotFoundException(NotFoundException.NotFoundExceptionType.PSYCHOLOGIST_NOT_FOUND));
            directoryEntity = mapper.partialUpdate(directory, directoryEntity);
            return mapper.toModel(directoryRepository.save(directoryEntity));
        } catch (ObjectOptimisticLockingFailureException | StaleObjectStateException ex) {
            throw new ConflictException(ConflictException.ConflictExceptionType.CONFLICT_LOCK_VERSION);
        }
    }

    @Override
    public Optional<Directory> findById(UUID id) {
        return directoryRepository.findById(id).map(mapper::toModel);
    }

    @Override
    public void deleteById(UUID id) {
        directoryRepository.deleteById(id);
    }

    @Override
    public void deleteAll() {
        directoryRepository.deleteAll();
    }

    @Override
    public List<Directory> findAll() {
        return this.directoryRepository.findAll().stream().map(mapper::toModel).toList();
    }

    @Override
    public List<Directory> findAllByType(DirectoryType type) {
        return this.directoryRepository.findAllByType(type).stream()
                .map(mapper::toModel)
                .toList();
    }

    @Override
    public List<Directory> batchCreate(List<Directory> directories) {
        return this.directoryRepository
                .saveAll(directories.stream().map(mapper::toEntity).toList())
                .stream()
                .map(mapper::toModel)
                .toList();
    }

    @Override
    public Page<Directory> findAll(Pageable pageable, String search, DirectoryType type) {
        Specification<DirectoryEntity> spec = DirectorySpecification.search(search, type);
        return directoryRepository.findAll(spec, pageable).map(mapper::toModel);
    }
}
