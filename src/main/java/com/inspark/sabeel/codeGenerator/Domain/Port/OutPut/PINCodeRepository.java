package com.inspark.sabeel.codeGenerator.Domain.Port.OutPut;

import com.inspark.sabeel.codeGenerator.Domain.Model.PINCode;

import java.util.Optional;

public interface PINCodeRepository {
    boolean existsByCode(Integer pinCodeValue);

    PINCode save(PINCode pinCode);

    Optional<PINCode> findByCode(Integer code);
}