// PINCodeService.java
package com.inspark.sabeel.codeGenerator.Domain.Service.PIN;

import com.inspark.sabeel.codeGenerator.Domain.Model.PINCode;
import com.inspark.sabeel.codeGenerator.Domain.Port.Input.PINCodeUseCase;
import com.inspark.sabeel.codeGenerator.Domain.Port.OutPut.PINCodeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class PINCodeService implements PINCodeUseCase {

    private final PINCodeRepository pinCodeRepository;
    private static final Random RANDOM = new Random();

    /**
     * Generates a unique PIN code and ensures it is saved only once in the database.
     *
     * @return The generated and persisted PINCode object.
     */
    @Override
    public PINCode generateUniquePINCode(int months) {
        Integer code;
        do {
            code = generateRandomPINCode();
            System.out.println("Checking uniqueness for PIN Code: " + code);
        } while (pinCodeRepository.existsByCode(code));

        // Create and save the PINCode (only once)
        LocalDateTime expirationDate = (months > 0) ? LocalDateTime.now().plusMonths(months) : LocalDateTime.now().plusYears(1);
        PINCode pinCode = new PINCode(code, expirationDate);

        PINCode savedPinCodeEntity = pinCodeRepository.save(pinCode);
        System.out.println("Persisteing Data: " + savedPinCodeEntity.toString());
        return savedPinCodeEntity;
    }

    @Override
    public PINCode verifyPINCode(Integer pinCode) {
        return pinCodeRepository.findByCode(pinCode)
                .orElseThrow(() -> new IllegalArgumentException("Invalid PIN code"));
    }

    /**
     * Generates a random 6-digit PIN code.
     *
     * @return A randomly generated 6-digit integer.
     */

    private Integer generateRandomPINCode() {
        return RANDOM.nextInt(900000) + 100000; // 6-digit PIN code
    }

    /**
     * Generates a random 6-digit PIN code.
     *
     * @return A randomly generated 6-digit integer.
     */


}
