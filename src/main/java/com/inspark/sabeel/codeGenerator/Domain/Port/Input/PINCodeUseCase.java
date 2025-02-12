package com.inspark.sabeel.codeGenerator.Domain.Port.Input;

import com.inspark.sabeel.codeGenerator.Domain.Model.PINCode;

public interface PINCodeUseCase {
    PINCode generateUniquePINCode(int months);

    PINCode verifyPINCode(Integer pinCode);

}