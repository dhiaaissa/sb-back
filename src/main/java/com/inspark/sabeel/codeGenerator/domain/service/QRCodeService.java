package com.inspark.sabeel.codeGenerator.domain.service;

import com.google.zxing.WriterException;
import com.inspark.sabeel.cloudstorage.domain.model.Blob;
import com.inspark.sabeel.cloudstorage.domain.service.CloudStorage;
import com.inspark.sabeel.codeGenerator.domain.model.PINCode;
import com.inspark.sabeel.codeGenerator.domain.model.QRCode;
import com.inspark.sabeel.codeGenerator.domain.port.Input.QRCodeUseCase;
import com.inspark.sabeel.codeGenerator.domain.port.output.QRCodes;
import com.inspark.sabeel.codeGenerator.infrastructure.utils.CustomMultipartFile;
import com.inspark.sabeel.exception.NotFoundException;
import com.inspark.sabeel.exception.QrCodeException;
import jakarta.transaction.Transactional;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
@Transactional
@RequiredArgsConstructor
public class QRCodeService implements QRCodeUseCase {

  private final QRCodes qrCodes;
  private final PINCodeService pinCodeService;
  private final CloudStorage cloudStorage;

  @Override
  public QRCode create(int months) {
    try {
      // Step 1: Generate a unique PIN code (only once)
      PINCode pinCode = pinCodeService.generate(months);
      // Step 3: Generate the QR code image as a BufferedImage
      BufferedImage qrCodeImage = this.qrCodes.generateQRCodeImage(pinCode.getCode());
      if (qrCodeImage == null) {
        throw new QrCodeException(QrCodeException.QrCodeExceptionType.QR_CODE_GENERATION_FAILED);
      }

      // Step 4: Convert the BufferedImage to a MultipartFile
      String fileName = "qr_code_" + pinCode.getCode() + ".png";
      ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
      javax.imageio.ImageIO.write(qrCodeImage, "png", byteArrayOutputStream);
      byte[] imageData = byteArrayOutputStream.toByteArray();

      MultipartFile multipartFile =
          new CustomMultipartFile(fileName, fileName, "image/png", imageData);

      // Step 5: Upload the image to AWS S3 using the AwsAdapter and get its URL
      Blob blob = cloudStorage.uploadImage(multipartFile);
      String qrCodeUrl = blob.getUrl();

      // Step 6: Create a new QRCode object with the S3 URL and expiration date
      LocalDateTime expirationDate =
          (months > 0) ? LocalDateTime.now().plusMonths(months) : LocalDateTime.now().plusYears(1);
      QRCode qrCode =
          QRCode.builder()
              .expirationDate(expirationDate)
              .pinCode(pinCode)
              .imageUrl(qrCodeUrl)
              .build();

      // Step 7: Save the QRCode to the database
      return qrCodes.save(qrCode);

    } catch (WriterException | IOException e) {
      throw new RuntimeException("Failed to generate or upload the QR code", e);
    }
  }

  @Override
  public QRCode findById(UUID id) {
    return qrCodes
        .findById(id)
        .orElseThrow(
            () ->
                new NotFoundException(
                    NotFoundException.NotFoundExceptionType.QR_CODE_NOT_FOUND, id));
  }

  @Override
  public QRCode verify(UUID qrCodeId) {
    return validateQRCode(qrCodeId);
  }

  public QRCode validateQRCode(UUID qrCodeId) {
    QRCode qrCode = findById(qrCodeId);

    if (qrCode.getExpirationDate().isBefore(LocalDateTime.now())) {
      throw new QrCodeException(QrCodeException.QrCodeExceptionType.QR_CODE_EXPIRED);
    }

    if (qrCode.isUsed()) {
      throw new QrCodeException(QrCodeException.QrCodeExceptionType.QR_CODE_USED);
    }

    qrCode.setUsed(true);
    return qrCodes.save(qrCode);
  }

  @Override
  public List<QRCode> createBulk(int amount, int months) {
    List<QRCode> qrCodes = new ArrayList<>();
    for (int i = 0; i < amount; i++) {
      QRCode qrCode = create(months);
      qrCodes.add(qrCode);
    }
    return qrCodes;
  }

  @Override
  public List<QRCode> findAll() {
    return qrCodes.findAll();
  }
}
