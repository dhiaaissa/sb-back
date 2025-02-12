package com.inspark.sabeel.codeGenerator.Domain.Port.OutPut;

import com.inspark.sabeel.codeGenerator.Domain.Model.PINCode;

public interface PINCodeRepository {
    boolean existsByCode(Integer pinCodeValue);

    PINCode save(PINCode pinCode);

    PINCode findByCode(Integer pinCode);
}