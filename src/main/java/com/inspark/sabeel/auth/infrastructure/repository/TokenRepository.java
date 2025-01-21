package com.inspark.sabeel.auth.infrastructure.repository;

import com.inspark.sabeel.auth.infrastructure.entity.TokenEntity;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TokenRepository extends JpaRepository<TokenEntity, Integer> {
  Optional<TokenEntity> findByToken(String token);

  void deleteByUsedTrue();
}
