// PINCodeService.java
package com.inspark.sabeel.codeGenerator.Domain.Service.PIN;

import com.inspark.sabeel.codeGenerator.Domain.Model.PINCode;
import com.inspark.sabeel.codeGenerator.Domain.Port.Input.PINCodeUseCase;
import com.inspark.sabeel.codeGenerator.Domain.Port.OutPut.PINCodeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;

@Service
public class PINCodeService implements PINCodeUseCase {

    private final PINCodeRepository pinCodeRepository;
    private static final Random RANDOM = new Random();

    @Autowired
    public PINCodeService(PINCodeRepository pinCodeRepository) {
        this.pinCodeRepository = pinCodeRepository;
    }

    /**
     * Generates a unique PIN code and ensures it is saved only once in the database.
     *
     * @return The generated and persisted PINCode object.
     */
    @Override
    public PINCode generateUniquePINCode() {
        Integer code;
        do {
            code = generateRandomPINCode();
            System.out.println("Checking uniqueness for PIN Code: " + code);
        } while (pinCodeRepository.existsByCode(code));

        // Create and save the PINCode (only once)
        PINCode pinCode = new PINCode(code, LocalDateTime.now().plusYears(1));

        PINCode savedPinCodeEntity = pinCodeRepository.save(pinCode);
        System.out.println("Persisteing Data: " + savedPinCodeEntity.toString());
        return savedPinCodeEntity;
    }

    private Integer generateRandomPINCode() {
        return RANDOM.nextInt(900000) + 100000; // 6-digit PIN code
    }

    /**
     * Generates a random 6-digit PIN code.
     *
     * @return A randomly generated 6-digit integer.
     */


    /**
     * Checks if a PIN code is valid (exists in the database).
     *
     * @param pinCode The PIN code to check.
     * @return True if the PIN code exists, false otherwise.
     */
    @Override
    public boolean isPINCodeValid(Integer pinCode) {
        return pinCodeRepository.existsByCode(pinCode);
    }

    /**
     * Checks if a PIN code has expired.
     *
     * @param pinCode The PIN code to check.
     * @return True if the PIN code has expired, false otherwise.
     */
    @Override
    public boolean isPINCodeExpired(Integer pinCode) {
        PINCode pinCodeEntity = pinCodeRepository.findByCode(pinCode);
        return pinCodeEntity != null && pinCodeEntity.getExpirationDate().isBefore(LocalDateTime.now());
    }

    /**
     * Checks if a PIN code has already been used.
     *
     * @param pinCode The PIN code to check.
     * @return True if the PIN code has been used, false otherwise.
     */
    @Override
    public boolean isPINCodeUsed(Integer pinCode) {
        PINCode pinCodeEntity = pinCodeRepository.findByCode(pinCode);
        return pinCodeEntity != null && pinCodeEntity.isUsed();
    }
}