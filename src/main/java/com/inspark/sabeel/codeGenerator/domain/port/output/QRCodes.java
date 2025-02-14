package com.inspark.sabeel.codeGenerator.domain.port.output;

import com.google.zxing.WriterException;
import com.inspark.sabeel.codeGenerator.domain.model.QRCode;
import java.awt.image.BufferedImage;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface QRCodes {

  /**
   * Generates a QR code image for the given data.
   *
   * @param text The content of the QR code (e.g., PIN code as an Integer).
   * @return The generated QR code image as a BufferedImage.
   * @throws WriterException If the QR code generation fails.
   */
  BufferedImage generateQRCodeImage(String text) throws WriterException;

  QRCode save(QRCode qrCode);

  Optional<QRCode> findById(UUID id);

  List<QRCode> findAll();
}
