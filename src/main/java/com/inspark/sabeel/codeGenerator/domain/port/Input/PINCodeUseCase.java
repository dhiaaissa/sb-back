package com.inspark.sabeel.codeGenerator.domain.port.Input;

import com.inspark.sabeel.codeGenerator.domain.model.PINCode;

public interface PINCodeUseCase {

  /**
   * Generates a unique PIN code and ensures it is saved only once in the database.
   *
   * @return The generated and persisted PINCode object.
   */
  PINCode generate(int months);

  /**
   * Generates a random 6-digit PIN code.
   *
   * @return A randomly generated 6-digit integer.
   */
  PINCode verify(String pinCode);
}
