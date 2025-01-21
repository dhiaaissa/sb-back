package com.inspark.sabeel.auth.domain.port.output;

import com.inspark.sabeel.auth.domain.enums.CodeStatus;
import com.inspark.sabeel.auth.domain.enums.CodeType;
import com.inspark.sabeel.auth.domain.model.AuthCode;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface Codes {

  void save(AuthCode authCode);

  void saveAll(List<AuthCode> authCodes);

  Optional<AuthCode> findByCode(String code);

  void update(AuthCode authCode);

  AuthCode findByUserId(UUID userId);

  List<AuthCode> findByUserIdAndStatus(UUID userId, CodeStatus status, CodeType type);

  AuthCode deleteByCode(UUID code);
}
