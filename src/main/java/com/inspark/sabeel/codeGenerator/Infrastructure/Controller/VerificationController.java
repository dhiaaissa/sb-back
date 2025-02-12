package com.inspark.sabeel.codeGenerator.Infrastructure.Controller;

import com.inspark.sabeel.codeGenerator.Domain.Model.PINCode;
import com.inspark.sabeel.codeGenerator.Domain.Model.QRCode;
import com.inspark.sabeel.codeGenerator.Domain.Service.PIN.PINCodeService;
import com.inspark.sabeel.codeGenerator.Domain.Service.QR.QRCodeService;
import com.inspark.sabeel.codeGenerator.Infrastructure.DTO.Request.PINCodeDTORequest;
import com.inspark.sabeel.codeGenerator.Infrastructure.DTO.Request.QR.QRCodeDTORequest;
import com.inspark.sabeel.codeGenerator.Infrastructure.DTO.Response.PINCodeDTOResponse;
import com.inspark.sabeel.codeGenerator.Infrastructure.DTO.Response.QRCodeDTOResponse;
import com.inspark.sabeel.codeGenerator.Infrastructure.Exception.PIN.InvalidPINCodeFormatException;
import com.inspark.sabeel.codeGenerator.Infrastructure.Exception.QR.InvalidQRCodeFormatException;
import com.inspark.sabeel.codeGenerator.Infrastructure.Mapper.PINCodeMapper;
import com.inspark.sabeel.codeGenerator.Infrastructure.Mapper.QRCodeMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/verify")
@RequiredArgsConstructor
public class VerificationController {

    private final QRCodeService qrCodeService;
    private final QRCodeMapper qrCodeMapper;
    private final PINCodeMapper pinCodeMapper;
    private final PINCodeService pinCodeService;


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

    @PostMapping("/pincode")
    public ResponseEntity<PINCodeDTOResponse> verifyQRCode(@RequestBody PINCodeDTORequest pinCodeDTORequest) throws InvalidPINCodeFormatException {
        Integer pinCode = pinCodeDTORequest.getCode();

        if (pinCode == null || pinCode <= 0) {
            throw new InvalidPINCodeFormatException("Invalid QR code format");
        }
        PINCode verifiedPINCode = pinCodeService.verifyPINCode(pinCode);
        // Return a success response
        return ResponseEntity.ok(this.pinCodeMapper.toDTO(verifiedPINCode));

    }

}