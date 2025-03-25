package com.inspark.sabeel.directory.domain.service;

import com.inspark.sabeel.directory.domain.enums.DirectoryType;
import com.inspark.sabeel.directory.domain.model.Directory;
import com.inspark.sabeel.directory.domain.port.input.DirectoryUseCases;
import com.inspark.sabeel.directory.domain.port.output.Directories;
import com.inspark.sabeel.exception.NotFoundException;
import com.inspark.sabeel.shared.annotation.DomainService;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@DomainService
@RequiredArgsConstructor
public class DirectoryService implements DirectoryUseCases {

    private final Directories directories;

    @Override
    public Directory create(Directory directory) {
        return directories.create(directory);
    }

    @Override
    public Directory update(Directory directory) {
        return directories.update(directory);
    }

    @Override
    public Directory findById(UUID id) {
        return directories
                .findById(id)
                .orElseThrow(
                        () -> new NotFoundException(NotFoundException.NotFoundExceptionType.PSYCHOLOGIST_NOT_FOUND));
    }

    @Override
    public void deleteById(UUID id) {
        directories.deleteById(id);
    }

    @Override
    public void deleteAll() {
        directories.deleteAll();
    }

    @Override
    public List<Directory> findAll(DirectoryType type) {
        if (type == null) {
            return directories.findAll();
        }
        return directories.findAllByType(type);
    }

    @Override
    public List<Directory> findAll() {
        return directories.findAll();
    }

    @Override
    public Page<Directory> findAll(Pageable pageable, String search, DirectoryType type) {
        return directories.findAll(pageable, search, type);
    }

    @Override
    public List<Directory> batchCreate(List<Directory> directories) {
        return this.directories.batchCreate(directories);
    }
}
