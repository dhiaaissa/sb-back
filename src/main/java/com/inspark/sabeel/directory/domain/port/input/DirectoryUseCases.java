package com.inspark.sabeel.directory.domain.port.input;

import com.inspark.sabeel.directory.domain.enums.DirectoryType;
import com.inspark.sabeel.directory.domain.model.Directory;
import java.util.List;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/** Interface for Directory use cases. */
public interface DirectoryUseCases {

    /**
     * Creates a new Directory.
     *
     * @param directory the Directory to create
     * @return the created Directory
     */
    Directory create(Directory directory);

    /**
     * Updates an existing Directory.
     *
     * @param directory the Directory to update
     * @return the updated Directory
     */
    Directory update(Directory directory);

    /**
     * Finds a Directory by its ID.
     *
     * @param id the ID of the Directory to find
     * @return the found Directory
     */
    Directory findById(UUID id);

    /**
     * Deletes a Directory by its ID.
     *
     * @param id the ID of the Directory to delete
     */
    void deleteById(UUID id);

    /** Deletes all Directories. */
    void deleteAll();

    /**
     * Finds all Directories.
     *
     * @return a list of all Directories
     */
    List<Directory> findAll(DirectoryType type);

    List<Directory> findAll();

    /**
     * Finds all Directories with pagination, search, and type filtering.
     *
     * @param pageable the pagination information
     * @param search the search query
     * @param type the type of Directory to filter by
     * @return a paginated list of Directories
     */
    Page<Directory> findAll(Pageable pageable, String search, DirectoryType type);

    /**
     * Creates multiple Directories in a batch.
     *
     * @param directories the list of Directories to create
     * @return a list of created Directories
     */
    List<Directory> batchCreate(List<Directory> directories);
}
