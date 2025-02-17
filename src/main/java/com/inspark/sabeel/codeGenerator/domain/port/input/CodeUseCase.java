package com.inspark.sabeel.codeGenerator.domain.port.input;

import com.inspark.sabeel.codeGenerator.domain.model.Code;
import java.util.List;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CodeUseCase {
  Code generatePINCode();

  Code generateQRCode(Short validityPeriodInMonths);

  Code findById(UUID id);

  List<Code> generateBulk(int amount, Short validityPeriodInMonths);

  Code verifyCode(String code);

  Page<Code> findAll(Pageable pageable);

  Code linkCode(String code, UUID userId);
}
