package com.inspark.sabeel.codeGenerator.infrastructure.adapter.persistence;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.inspark.sabeel.codeGenerator.domain.model.QRCode;
import com.inspark.sabeel.codeGenerator.domain.port.output.QRCodes;
import com.inspark.sabeel.codeGenerator.infrastructure.entity.QRCodeEntity;
import com.inspark.sabeel.codeGenerator.infrastructure.mapper.QRCodeMapper;
import com.inspark.sabeel.codeGenerator.infrastructure.repository.QRCodeRepository;
import java.awt.image.BufferedImage;
import java.util.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class QrCodeJpaAdapter implements QRCodes {

  private final QRCodeRepository qrCodeRepository;
  private final QRCodeMapper qrCodeMapper;

  @Override
  public BufferedImage generateQRCodeImage(String text) throws WriterException {
    if (text == null || text.isEmpty()) {
      throw new IllegalArgumentException("Data cannot be null, empty, or less than or equal to 0");
    }

    QRCodeWriter qrCodeWriter = new QRCodeWriter();
    Map<EncodeHintType, Object> hints = new HashMap<>();
    hints.put(
        EncodeHintType.ERROR_CORRECTION, com.google.zxing.qrcode.decoder.ErrorCorrectionLevel.H);
    hints.put(EncodeHintType.CHARACTER_SET, "UTF-8");
    hints.put(EncodeHintType.MARGIN, 1);

    try {
      BitMatrix bitMatrix = qrCodeWriter.encode(text, BarcodeFormat.QR_CODE, 200, 200, hints);
      return MatrixToImageWriter.toBufferedImage(bitMatrix);
    } catch (Exception e) {
      throw new WriterException();
    }
  }

  @Override
  public QRCode save(QRCode qrCode) {
    QRCodeEntity qrCodeEntity = this.qrCodeMapper.toEntity(qrCode);
    return this.qrCodeMapper.toModel(this.qrCodeRepository.save(qrCodeEntity));
  }

  @Override
  public Optional<QRCode> findById(UUID id) {
    return this.qrCodeRepository.findById(id).map(this.qrCodeMapper::toModel);
  }

  @Override
  public List<QRCode> findAll() {
    return this.qrCodeMapper.toModels(this.qrCodeRepository.findAll());
  }
}
