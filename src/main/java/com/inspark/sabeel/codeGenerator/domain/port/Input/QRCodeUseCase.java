package com.inspark.sabeel.codeGenerator.domain.port.Input;

import com.inspark.sabeel.codeGenerator.domain.model.QRCode;
import java.util.List;
import java.util.UUID;

public interface QRCodeUseCase {
  QRCode create(int amount);

  QRCode findById(UUID id);

  List<QRCode> createBulk(int amount, int months);

  QRCode verify(UUID qrCodeId);

  List<QRCode> findAll();
}
