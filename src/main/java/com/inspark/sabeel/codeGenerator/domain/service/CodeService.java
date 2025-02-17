package com.inspark.sabeel.codeGenerator.domain.service;

import com.inspark.sabeel.auth.domain.utils.GenerateActivationCode;
import com.inspark.sabeel.cloudstorage.domain.model.Blob;
import com.inspark.sabeel.cloudstorage.domain.service.CloudStorage;
import com.inspark.sabeel.codeGenerator.domain.enums.PinCodeStatus;
import com.inspark.sabeel.codeGenerator.domain.model.Code;
import com.inspark.sabeel.codeGenerator.domain.port.input.CodeUseCase;
import com.inspark.sabeel.codeGenerator.domain.port.output.Codes;
import com.inspark.sabeel.codeGenerator.infrastructure.utils.CustomMultipartFile;
import com.inspark.sabeel.exception.BadRequestException;
import com.inspark.sabeel.exception.NotFoundException;
import com.inspark.sabeel.exception.QrCodeException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static com.inspark.sabeel.exception.BadRequestException.BadRequestExceptionType.EXPIRED_PIN_CODE;
import static com.inspark.sabeel.exception.BadRequestException.BadRequestExceptionType.INVALID_PIN_CODE;

@Service
@Transactional
@RequiredArgsConstructor
public class CodeService implements CodeUseCase {

    private final Codes codes;
    private final CloudStorage cloudStorage;

    @Override
    public Code generatePINCode() {
        String code;
        do {
            code = generateRandomCode();
        } while (codes.existsByCode(code));

        Code pinCode = new Code();
        pinCode.setCode(code);
        return (pinCode);
    }

    @Override
    public Code generateQRCode(Integer months) {
        Code pinCode = generatePINCode();
        BufferedImage qrCodeImage = this.codes.generateQRCodeImage(pinCode.getCode());
        if (qrCodeImage == null) {
            throw new QrCodeException(QrCodeException.QrCodeExceptionType.QR_CODE_GENERATION_FAILED);
        }

        String fileName = "qr_code_" + pinCode.getCode() + ".png";
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            javax.imageio.ImageIO.write(qrCodeImage, "png", byteArrayOutputStream);
        } catch (IOException e) {
            throw new RuntimeException("Failed to generate QR code image", e);
        }
        byte[] imageData = byteArrayOutputStream.toByteArray();

        MultipartFile multipartFile = new CustomMultipartFile(fileName, fileName, "image/png", imageData);
        Blob blob = cloudStorage.uploadImage(multipartFile);
        String qrCodeUrl = blob.getUrl();

//         this line below is for testing
//        String qrCodeUrl = "https://www.google.com";

        Code createdCode = Code.builder()
                .id(pinCode.getId())
                .code(pinCode.getCode())
                .expirationDate(null)
                .duration(months)
                .imageUrl(qrCodeUrl)
                .pinCodeStatus(PinCodeStatus.NOT_USED)
                .build();
        //todo null check
        return codes.save(createdCode);

    }

    @Override
    public Code findById(UUID id) {
        return codes.findById(id).orElseThrow(() -> new NotFoundException(NotFoundException.NotFoundExceptionType.CODE_NOT_FOUND, id));
    }

    @Override
    public Code verifyCode(String code) {
        Code foundCode = codes.findByCode(code).orElseThrow(() -> new BadRequestException(INVALID_PIN_CODE));
        if (foundCode.getExpirationDate().isBefore(LocalDateTime.now())) {
            throw new BadRequestException(EXPIRED_PIN_CODE);
        }
        return foundCode;
    }

    @Override
    public Page<Code> findAll(Pageable pageable) {
        return codes.findAll(pageable);
    }

    @Override
    public List<Code> generateBulk(int amount, int months) {
        List<Code> codeList = new ArrayList<>();
        for (int i = 0; i < amount; i++) {
            Code code = generateQRCode(months);
            codeList.add(code);
        }
        return codeList;
    }

    private String generateRandomCode() {
        return GenerateActivationCode.generate();
    }
}