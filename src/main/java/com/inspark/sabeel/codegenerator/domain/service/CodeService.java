package com.inspark.sabeel.codegenerator.domain.service;

import static com.inspark.sabeel.codegenerator.domain.enums.PinCodeStatus.NOT_USED;
import static com.inspark.sabeel.exception.BadRequestException.BadRequestExceptionType.EXPIRED_PIN_CODE;
import static com.inspark.sabeel.exception.BadRequestException.BadRequestExceptionType.INVALID_PIN_CODE;

import com.inspark.sabeel.auth.domain.port.output.IdentityProvider;
import com.inspark.sabeel.auth.domain.utils.GenerateActivationCode;
import com.inspark.sabeel.cloudstorage.domain.model.Blob;
import com.inspark.sabeel.cloudstorage.domain.service.CloudStorage;
import com.inspark.sabeel.codegenerator.domain.enums.PinCodeStatus;
import com.inspark.sabeel.codegenerator.domain.model.Code;
import com.inspark.sabeel.codegenerator.domain.port.input.CodeUseCase;
import com.inspark.sabeel.codegenerator.domain.port.output.Codes;
import com.inspark.sabeel.codegenerator.infrastructure.utils.CustomMultipartFile;
import com.inspark.sabeel.exception.BadRequestException;
import com.inspark.sabeel.exception.NotFoundException;
import com.inspark.sabeel.exception.QrCodeException;
import com.inspark.sabeel.users.domain.model.User;
import com.inspark.sabeel.users.domain.port.output.Users;
import jakarta.transaction.Transactional;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
@Transactional
@RequiredArgsConstructor
public class CodeService implements CodeUseCase {

    private final Codes codes;
    private final CloudStorage cloudStorage;
    private final Users users;
    private final IdentityProvider identityProvider;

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
    public Code generateQRCode(Short validityPeriodInMonths) {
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
                .validityPeriodInMonths(validityPeriodInMonths)
                .imageUrl(qrCodeUrl)
                .status(NOT_USED)
                .build();
        // todo null check
        return codes.save(createdCode);
    }

    @Override
    public Code findById(UUID id) {
        return codes.findById(id)
                .orElseThrow(() -> new NotFoundException(NotFoundException.NotFoundExceptionType.CODE_NOT_FOUND, id));
    }

    @Override
    public Code verifyCode(String code) {

        if (code.length() != 6) {
            throw new BadRequestException(INVALID_PIN_CODE);
        }

        Code foundCode = codes.findByCode(code).orElseThrow(() -> new BadRequestException(INVALID_PIN_CODE));
        if (foundCode.getStatus() == PinCodeStatus.USED) {
            throw new BadRequestException(EXPIRED_PIN_CODE);
        }
        return foundCode;
    }

    @Override
    public Page<Code> findAll(Pageable pageable) {
        return codes.findAll(pageable);
    }

    @Override
    public List<Code> findCodesByUserId(UUID userId) {
        return codes.findCodesByUserId(userId);
    }

    @Override
    public Code linkCode(String code, UUID userId) {
        Code foundCode = verifyCode(code);

        if (!this.codes.findCodesByUserId(userId).isEmpty()) {
            throw new BadRequestException(BadRequestException.BadRequestExceptionType.CODE_ALREADY_LINKED);
        }
        if (foundCode.getUserId() != null) {
            // Code is already linked to a user, so we disable the user that is trying to link the code
            identityProvider.disableUser(String.valueOf(userId));
            throw new BadRequestException(BadRequestException.BadRequestExceptionType.CODE_ALREADY_LINKED);
        }

        User user = users.findById(userId)
                .orElseThrow(
                        () -> new NotFoundException(NotFoundException.NotFoundExceptionType.USER_NOT_FOUND, userId));
        foundCode.setUserId(user.getId());
        foundCode.setStatus(PinCodeStatus.USED);
        foundCode.setActivatedAt(LocalDateTime.now());
        foundCode.setExpirationDate(LocalDateTime.now().plusMonths(foundCode.getValidityPeriodInMonths()));
        return codes.save(foundCode);
    }

    @Override
    public Map<String, Object> getQrCodesStats() {
        return codes.getQrCodesStats();
    }

    @Override
    public Code extendCodeDuration(UUID codeId, Short periodInMonths) {
        Code code = findById(codeId);
        code.setExpirationDate(code.getExpirationDate().plusMonths(periodInMonths));
        code.setValidityPeriodInMonths((short) (code.getValidityPeriodInMonths() + periodInMonths));
        return codes.save(code);
    }

    @Override
    public List<Code> generateBulk(int amount, Short validityPeriodInMonths) {
        List<Code> codeList = new ArrayList<>();
        for (int i = 0; i < amount; i++) {
            Code code = generateQRCode(validityPeriodInMonths);
            codeList.add(code);
        }
        return codeList;
    }

    private String generateRandomCode() {
        return GenerateActivationCode.generate();
    }
}
