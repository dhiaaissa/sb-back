package com.inspark.sabeel.directory.domain.port.input;

import com.inspark.sabeel.directory.domain.enums.DirectoryType;
import com.inspark.sabeel.directory.domain.model.Directory;
import java.util.List;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface DirectoryUseCases {
    Directory create(Directory directory);

    Directory update(Directory directory);

    Directory findById(UUID id);

    void deleteById(UUID id);

    List<Directory> findAll();

    Page<Directory> findAll(Pageable pageable, String search, DirectoryType type);

    List<Directory> batchCreate(List<Directory> directories);
}
