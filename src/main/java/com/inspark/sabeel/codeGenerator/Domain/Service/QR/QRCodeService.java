package com.inspark.sabeel.codeGenerator.Domain.Service.QR;

import com.google.zxing.WriterException;
import com.inspark.sabeel.cloudstorage.domain.model.Blob;
import com.inspark.sabeel.cloudstorage.domain.service.CloudStorage;
import com.inspark.sabeel.codeGenerator.Domain.Model.PINCode;
import com.inspark.sabeel.codeGenerator.Domain.Model.QRCode;
import com.inspark.sabeel.codeGenerator.Domain.Port.Input.QRCodeUseCase;
import com.inspark.sabeel.codeGenerator.Domain.Port.OutPut.PINCodeRepository;
import com.inspark.sabeel.codeGenerator.Domain.Port.OutPut.QRCodeRepository;
import com.inspark.sabeel.codeGenerator.Domain.Service.PIN.PINCodeService;
import com.inspark.sabeel.codeGenerator.Infrastructure.Exception.QRCodeExpiredException;
import com.inspark.sabeel.codeGenerator.Infrastructure.Exception.QRCodeGenerationException;
import com.inspark.sabeel.codeGenerator.Infrastructure.Exception.QRCodeNotFoundException;
import com.inspark.sabeel.codeGenerator.Infrastructure.Exception.QRCodeUsedException;
import com.inspark.sabeel.codeGenerator.Infrastructure.Utils.CustomMultipartFile;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.time.LocalDateTime;

@Service
@Transactional
@RequiredArgsConstructor
public class QRCodeService implements QRCodeUseCase {

    private final QRCodeRepository qrCodeRepository;
    private final PINCodeService pinCodeService;
    private final PINCodeRepository pinCodeRepository;
    private final CloudStorage cloudStorage;


    @Override
    public QRCode createQRCode() {
        try {
            // Step 1: Generate a unique PIN code (only once)
            PINCode pinCode = pinCodeService.generateUniquePINCode();
            // Step 3: Generate the QR code image as a BufferedImage
            BufferedImage qrCodeImage = QRCodeGenerator.generateQRCodeImage(pinCode.getCode()); //value of code is 123456
            if (qrCodeImage == null) {
                throw new QRCodeGenerationException("Failed to generate QR code image");
            }

            // Step 4: Convert the BufferedImage to a MultipartFile
            String fileName = "qr_code_" + pinCode.getCode() + ".png";
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            javax.imageio.ImageIO.write(qrCodeImage, "png", byteArrayOutputStream);
            byte[] imageData = byteArrayOutputStream.toByteArray();

            MultipartFile multipartFile = new CustomMultipartFile(
                    fileName,
                    fileName,
                    "image/png",
                    imageData
            );

            // Step 5: Upload the image to AWS S3 using the AwsAdapter and get its URL
            Blob blob = cloudStorage.uploadImage(multipartFile); // Use the existing uploadImage method
            String qrCodeUrl = blob.getUrl(); // Extract the URL from the Blob object

            // Step 6: Create a new QRCode object with the S3 URL
            QRCode qrCode = QRCode.builder()
                    .expirationDate(LocalDateTime.now().plusDays(1))
                    .pinCode(pinCode)
                    .imageUrl(qrCodeUrl)
                    .build();


            // Step 7: Save the QRCode to the database
            return qrCodeRepository.save(qrCode);

        } catch (WriterException | IOException e) {
            throw new RuntimeException("Failed to generate or upload the QR code", e);
        }
    }

    @Override
    public QRCode getQRCodeById(Long id) {
        return qrCodeRepository.findById(id)
                .orElseThrow(() -> new QRCodeNotFoundException("QR code not found"));
    }

    @Override
    public QRCode verifyQRCode(Long qrCodeId) {
        return validateQRCode(qrCodeId);
    }

    public QRCode validateQRCode(Long qrCodeId) {
        QRCode qrCode = getQRCodeById(qrCodeId);

        if (qrCode.getExpirationDate().isBefore(LocalDateTime.now())) {
            throw new QRCodeExpiredException("QR code has expired");
        }

        if (qrCode.isUsed()) {
            throw new QRCodeUsedException("QR code has already been used");
        }

        qrCode.setUsed(true);
        return qrCodeRepository.save(qrCode);
    }
}