package com.inspark.sabeel.codeGenerator.Domain.Service.QR;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;

import java.awt.image.BufferedImage;
import java.util.HashMap;
import java.util.Map;

public class QRCodeGenerator {

    /**
     * Generates a QR code image for the given data.
     *
     * @param data The content of the QR code (e.g., PIN code as an Integer).
     * @return The generated QR code image as a BufferedImage.
     * @throws WriterException If the QR code generation fails.
     */
    public static BufferedImage generateQRCodeImage(Integer data) throws WriterException {
        if (data == null || data <= 0) {
            throw new IllegalArgumentException("Data cannot be null, empty, or less than or equal to 0");
        }

        String dataString = data.toString();

        QRCodeWriter qrCodeWriter = new QRCodeWriter();
        Map<EncodeHintType, Object> hints = new HashMap<>();
        hints.put(EncodeHintType.ERROR_CORRECTION, com.google.zxing.qrcode.decoder.ErrorCorrectionLevel.H);
        hints.put(EncodeHintType.CHARACTER_SET, "UTF-8");
        hints.put(EncodeHintType.MARGIN, 1);

        try {
            BitMatrix bitMatrix = qrCodeWriter.encode(dataString, BarcodeFormat.QR_CODE, 200, 200, hints);
            return MatrixToImageWriter.toBufferedImage(bitMatrix);
        } catch (Exception e) {
            throw new WriterException();
        }
    }
}