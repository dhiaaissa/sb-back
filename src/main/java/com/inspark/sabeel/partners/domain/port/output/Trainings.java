package com.inspark.sabeel.partners.domain.port.output;

import com.inspark.sabeel.partners.domain.model.Training;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface Trainings {
    Training create(Training training);

    Training update(Training training);

    Optional<Training> findById(UUID id);

    List<Training> findAll();

    Page<Training> findNearbyTrainings(double latitude, double longitude, double distance, Pageable pageable);

    Page<Training> findAllPaginated(String search, Pageable pageable, UUID partnerId);

    void deleteById(UUID id);

	List<Training> findFavoriteTrainings();
}
