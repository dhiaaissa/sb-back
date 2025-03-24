package com.inspark.sabeel.directory.domain.port.output;

import com.inspark.sabeel.directory.domain.enums.DirectoryType;
import com.inspark.sabeel.directory.domain.model.Directory;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface Directories {
    Directory create(Directory directory);

    Directory update(Directory directory);

    Optional<Directory> findById(UUID id);

    void deleteById(UUID id);

    void deleteAll();

    List<Directory> findAll();

    List<Directory> findAllByType(DirectoryType type);

    List<Directory> batchCreate(List<Directory> directories);

    Page<Directory> findAll(Pageable pageable, String search, DirectoryType type);
}
