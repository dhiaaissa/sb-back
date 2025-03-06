package com.inspark.sabeel.codegenerator.infrastructure.adapter.persistence;

import static com.inspark.sabeel.codegenerator.domain.enums.PinCodeStatus.USED;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.inspark.sabeel.codegenerator.domain.enums.PinCodeStatus;
import com.inspark.sabeel.codegenerator.domain.model.Code;
import com.inspark.sabeel.codegenerator.domain.port.output.Codes;
import com.inspark.sabeel.codegenerator.infrastructure.entity.CodeEntity;
import com.inspark.sabeel.codegenerator.infrastructure.mapper.CodeMapper;
import com.inspark.sabeel.codegenerator.infrastructure.repository.CodeRepository;
import java.awt.image.BufferedImage;
import java.util.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CodeAdapter implements Codes {

    private final CodeRepository codeRepository;
    private final CodeMapper codeMapper;

    @Override
    public Code save(Code code) {
        CodeEntity codeEntity = this.codeMapper.toEntity(code);
        return this.codeMapper.toModel(this.codeRepository.save(codeEntity));
    }

    @Override
    public Optional<Code> findById(UUID id) {
        return this.codeRepository.findById(id).map(this.codeMapper::toModel);
    }

    @Override
    public Optional<Code> findByCode(String code) {
        return this.codeRepository.findByCode(code).map(this.codeMapper::toModel);
    }

    @Override
    public boolean existsByCode(String code) {
        return this.codeRepository.existsByCode(code);
    }

    @Override
    public Page<Code> findAll(Pageable pageable) {
        return codeRepository.findAll(pageable).map(this.codeMapper::toModel);
    }

    @Override
    public List<Code> findCodesByUserId(UUID userId) {
        return codeRepository.findByUserId(userId).stream()
                .map(this.codeMapper::toModel)
                .toList();
    }

    @Override
    public Map<String, Object> getQrCodesStats() {
        return Map.of(
                "total", codeRepository.count(),
                "used", codeRepository.countByStatus(USED),
                "unused", codeRepository.countByStatus(PinCodeStatus.NOT_USED));
    }

    @Override
    public BufferedImage generateQRCodeImage(String text) {
        if (text == null || text.isEmpty()) {
            throw new IllegalArgumentException("Data cannot be null, empty, or less than or equal to 0");
        }

        QRCodeWriter qrCodeWriter = new QRCodeWriter();
        Map<EncodeHintType, Object> hints = new HashMap<>();
        hints.put(EncodeHintType.ERROR_CORRECTION, com.google.zxing.qrcode.decoder.ErrorCorrectionLevel.H);
        hints.put(EncodeHintType.CHARACTER_SET, "UTF-8");
        hints.put(EncodeHintType.MARGIN, 1);

        try {
            BitMatrix bitMatrix = qrCodeWriter.encode(text, BarcodeFormat.QR_CODE, 200, 200, hints);
            return MatrixToImageWriter.toBufferedImage(bitMatrix);
        } catch (Exception e) {
            throw new RuntimeException("Failed to generate QR code", e);
        }
    }
}
