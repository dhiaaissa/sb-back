package com.inspark.sabeel.partners.domain.port.input;

import com.inspark.sabeel.partners.domain.model.Training;
import java.util.List;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface TrainingUseCases {
  Training create(Training training);

  Training update(Training training);

  Training findById(UUID id);

  List<Training> findAll();

  Page<Training> findAllPaginated(String search, Pageable pageable);

  void deleteById(UUID id);
}
