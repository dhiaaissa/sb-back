package com.inspark.sabeel.codegenerator.domain.port.input;

import com.inspark.sabeel.codegenerator.domain.model.Code;
import jakarta.validation.constraints.Min;
import java.util.List;
import java.util.Map;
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

    List<Code> findCodesByUserId(UUID userId);

    Code linkCode(String code, UUID userId);

    Map<String, Object> getQrCodesStats();

    Code extendCodeDuration(UUID codeId, @Min(1) Short periodInMonths);
}
