package com.inspark.sabeel.codeGenerator.infrastructure.controller;

import com.inspark.sabeel.codeGenerator.domain.model.PINCode;
import com.inspark.sabeel.codeGenerator.domain.model.QRCode;
import com.inspark.sabeel.codeGenerator.domain.service.PINCodeService;
import com.inspark.sabeel.codeGenerator.domain.service.QRCodeService;
import com.inspark.sabeel.codeGenerator.infrastructure.dto.Request.GenerateRequest;
import com.inspark.sabeel.codeGenerator.infrastructure.dto.Response.PINCodeResponse;
import com.inspark.sabeel.codeGenerator.infrastructure.dto.Response.QRCodeResponse;
import com.inspark.sabeel.codeGenerator.infrastructure.mapper.PINCodeMapper;
import com.inspark.sabeel.codeGenerator.infrastructure.mapper.QRCodeMapper;
import java.util.List;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/generate")
@RequiredArgsConstructor
public class GeneratorController {

  private final QRCodeService qrCodeService;
  private final PINCodeService pinCodeService;
  private final QRCodeMapper qrCodeMapper;
  private final PINCodeMapper pinCodeMapper;

  @PostMapping("/qrcode")
  public ResponseEntity<QRCodeResponse> createQRCode(@RequestBody GenerateRequest request) {
    QRCode createdQRCode = qrCodeService.create(request.month());
    QRCodeResponse response = qrCodeMapper.toDTO(createdQRCode);
    return ResponseEntity.ok(response);
  }

  @PostMapping("/qrcodes")
  public ResponseEntity<List<QRCodeResponse>> createQRCodes(@RequestBody GenerateRequest request) {
    List<QRCode> createdQRCodes = qrCodeService.createBulk(request.amount(), request.month());

    List<QRCodeResponse> response =
        createdQRCodes.stream().map(qrCodeMapper::toDTO).collect(Collectors.toList());

    return ResponseEntity.ok(response);
  }

  @PostMapping("/qrcodes/all")
  public ResponseEntity<List<QRCodeResponse>> getAllQRCodes() {
    List<QRCode> qrCodes = qrCodeService.findAll();
    List<QRCodeResponse> response =
        qrCodes.stream().map(qrCodeMapper::toDTO).collect(Collectors.toList());
    return ResponseEntity.ok(response);
  }

  @PostMapping("/pincode")
  public ResponseEntity<PINCodeResponse> generatePINCode(@RequestBody GenerateRequest request) {
    PINCode generatedPINCode = pinCodeService.generate(request.month());
    PINCodeResponse response = pinCodeMapper.toDTO(generatedPINCode);
    return ResponseEntity.ok(response);
  }
}
