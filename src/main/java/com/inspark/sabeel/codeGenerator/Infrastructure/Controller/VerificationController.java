package com.inspark.sabeel.codeGenerator.Infrastructure.Controller;

import com.inspark.sabeel.codeGenerator.Domain.Model.QRCode;
import com.inspark.sabeel.codeGenerator.Domain.Service.QR.QRCodeService;
import com.inspark.sabeel.codeGenerator.Infrastructure.DTO.Request.QRCodeDTORequest;
import com.inspark.sabeel.codeGenerator.Infrastructure.DTO.Response.QRCodeDTOResponse;
import com.inspark.sabeel.codeGenerator.Infrastructure.Exception.InvalidQRCodeFormatException;
import com.inspark.sabeel.codeGenerator.Infrastructure.Mapper.QRCodeMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/verify")
@RequiredArgsConstructor
public class VerificationController {

    private final QRCodeService qrCodeService;
    private final QRCodeMapper qrCodeMapper;


    @PostMapping("/qrcode")
    public ResponseEntity<QRCodeDTOResponse> verifyQRCode(@RequestBody QRCodeDTORequest qrCodeDTORequest) {
        Long qrCodeId = qrCodeDTORequest.getQrCodeId();

        if (qrCodeId == null || qrCodeId <= 0) {
            throw new InvalidQRCodeFormatException("Invalid QR code format");
        }
        QRCode verifiedQRCode = qrCodeService.verifyQRCode(qrCodeId);
        // Return a success response
        return ResponseEntity.ok(this.qrCodeMapper.toDTO(verifiedQRCode));

    }
}