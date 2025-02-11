package com.inspark.sabeel.codeGenerator.Domain.Port.Input;

import com.inspark.sabeel.codeGenerator.Domain.Model.PINCode;

public interface PINCodeUseCase {
    PINCode generateUniquePINCode();
    boolean isPINCodeValid(Integer pinCode);
    boolean isPINCodeExpired(Integer pinCode);
    boolean isPINCodeUsed(Integer pinCode);
}