package com.inspark.sabeel.codeGenerator.Infrastructure.Controller;

import com.inspark.sabeel.codeGenerator.Domain.Model.PINCode;
import com.inspark.sabeel.codeGenerator.Domain.Model.QRCode;
import com.inspark.sabeel.codeGenerator.Domain.Service.PIN.PINCodeService;
import com.inspark.sabeel.codeGenerator.Domain.Service.QR.QRCodeService;
import com.inspark.sabeel.codeGenerator.Infrastructure.DTO.Request.QR.MultiQRGenerateDTO;
import com.inspark.sabeel.codeGenerator.Infrastructure.DTO.Request.QR.SingleQRgenerateDTO;
import com.inspark.sabeel.codeGenerator.Infrastructure.DTO.Response.PINCodeDTOResponse;
import com.inspark.sabeel.codeGenerator.Infrastructure.DTO.Response.QRCodeDTOResponse;
import com.inspark.sabeel.codeGenerator.Infrastructure.Mapper.PINCodeMapper;
import com.inspark.sabeel.codeGenerator.Infrastructure.Mapper.QRCodeMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/generate")
public class GeneratorController {

    private final QRCodeService qrCodeService;
    private final PINCodeService pinCodeService;
    private final QRCodeMapper qrCodeMapper;
    private final PINCodeMapper pinCodeMapper;

    @Autowired
    public GeneratorController(QRCodeService qrCodeService, PINCodeService pinCodeService, QRCodeMapper qrCodeMapper, PINCodeMapper pinCodeMapper) {
        this.qrCodeService = qrCodeService;
        this.pinCodeService = pinCodeService;
        this.qrCodeMapper = qrCodeMapper;
        this.pinCodeMapper = pinCodeMapper;
    }

    // Endpoint to generate a QR code with a unique PIN code
    @PostMapping("/qrcode")
    public ResponseEntity<QRCodeDTOResponse> createQRCode(@RequestBody SingleQRgenerateDTO request) {
        QRCode createdQRCode = qrCodeService.createQRCode(request.getMonth());
        QRCodeDTOResponse response = qrCodeMapper.toDTO(createdQRCode);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/qrcodes")
    public ResponseEntity<List<QRCodeDTOResponse>> createQRCodes(@RequestBody MultiQRGenerateDTO request) {
        List<QRCode> createdQRCodes = qrCodeService.createAmountOfQRCode(request.getAmount(), request.getMonth());

        List<QRCodeDTOResponse> response = createdQRCodes.stream()
                .map(qrCodeMapper::toDTO)
                .collect(Collectors.toList());

        return ResponseEntity.ok(response);
    }

    @PostMapping("/qrcodes/all")
    public ResponseEntity<List<QRCodeDTOResponse>> getAllQRCodes() {
        List<QRCode> qrCodes = qrCodeService.getAllQRCode();
        List<QRCodeDTOResponse> response = qrCodes.stream()
                .map(qrCodeMapper::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(response);
    }

    // Endpoint to generate a unique PIN code
    @PostMapping("/pincode")
    public ResponseEntity<PINCodeDTOResponse> generatePINCode(@RequestBody SingleQRgenerateDTO request) {
        PINCode generatedPINCode = pinCodeService.generateUniquePINCode(request.getMonth());
        PINCodeDTOResponse response = pinCodeMapper.toDTO(generatedPINCode);
        return ResponseEntity.ok(response);
    }
}