package com.inspark.sabeel.profilling.domain.port.output;

import com.inspark.sabeel.profilling.domain.model.UserTraining;
import java.util.Optional;
import java.util.UUID;

public interface UserTrainings {
  UserTraining save(UserTraining userTraining);

  UserTraining modify(UserTraining userTraining, UUID userId);

  UserTraining getByUserId(UUID userId);

  Optional<UserTraining> getById(UUID id);

  void deleteById(UUID id);
}
