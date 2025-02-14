package com.inspark.sabeel.codeGenerator.domain.port.output;

import com.inspark.sabeel.codeGenerator.domain.model.PINCode;
import java.util.Optional;

public interface PINCodes {
  boolean existsByCode(String code);

  PINCode save(PINCode pinCode);

  Optional<PINCode> findByCode(String code);
}
