// PINCodeService.java
package com.inspark.sabeel.codeGenerator.domain.service;

import static com.inspark.sabeel.exception.BadRequestException.BadRequestExceptionType.EXPIRED_PIN_CODE;
import static com.inspark.sabeel.exception.BadRequestException.BadRequestExceptionType.INVALID_PIN_CODE;

import com.inspark.sabeel.auth.domain.utils.GenerateActivationCode;
import com.inspark.sabeel.codeGenerator.domain.model.PINCode;
import com.inspark.sabeel.codeGenerator.domain.port.Input.PINCodeUseCase;
import com.inspark.sabeel.codeGenerator.domain.port.output.PINCodes;
import com.inspark.sabeel.exception.BadRequestException;
import java.time.LocalDateTime;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PINCodeService implements PINCodeUseCase {

  private final PINCodes pinCodes;

  @Override
  public PINCode generate(int months) {
    String code;
    do {
      code = generateRandomPINCode();
    } while (pinCodes.existsByCode(code));

    // Create and save the PINCode (only once)
    LocalDateTime expirationDate =
        (months > 0) ? LocalDateTime.now().plusMonths(months) : LocalDateTime.now().plusYears(1);
    PINCode pinCode =
        PINCode.builder().code(code).expirationDate(expirationDate).used(false).build();

    return pinCodes.save(pinCode);
  }

  @Override
  public PINCode verify(String pinCode) {

    PINCode pincode =
        pinCodes.findByCode(pinCode).orElseThrow(() -> new BadRequestException(INVALID_PIN_CODE));
    if (pincode.getExpirationDate().isBefore(LocalDateTime.now())) {
      throw new BadRequestException(EXPIRED_PIN_CODE);
    }
    return pincode;
  }

  private String generateRandomPINCode() {
    return GenerateActivationCode.generate();
  }
}
