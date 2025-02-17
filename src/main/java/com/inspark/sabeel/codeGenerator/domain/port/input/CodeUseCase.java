package com.inspark.sabeel.codeGenerator.domain.port.input;

import com.inspark.sabeel.codeGenerator.domain.model.Code;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.UUID;

public interface CodeUseCase {
    Code generatePINCode();

    Code generateQRCode(Integer months);

    Code findById(UUID id);

    List<Code> generateBulk(int amount, int months);

    Code verifyCode(String code);

    Page<Code> findAll(Pageable pageable);
}