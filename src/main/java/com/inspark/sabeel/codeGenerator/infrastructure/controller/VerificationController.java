package com.inspark.sabeel.codeGenerator.infrastructure.controller;

import com.inspark.sabeel.codeGenerator.domain.model.PINCode;
import com.inspark.sabeel.codeGenerator.domain.model.QRCode;
import com.inspark.sabeel.codeGenerator.domain.service.PINCodeService;
import com.inspark.sabeel.codeGenerator.domain.service.QRCodeService;
import com.inspark.sabeel.codeGenerator.infrastructure.dto.Response.PINCodeResponse;
import com.inspark.sabeel.codeGenerator.infrastructure.dto.Response.QRCodeResponse;
import com.inspark.sabeel.codeGenerator.infrastructure.mapper.PINCodeMapper;
import com.inspark.sabeel.codeGenerator.infrastructure.mapper.QRCodeMapper;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/verify")
@RequiredArgsConstructor
public class VerificationController {

  private final QRCodeService qrCodeService;
  private final QRCodeMapper qrCodeMapper;
  private final PINCodeMapper pinCodeMapper;
  private final PINCodeService pinCodeService;

  @PostMapping("/qrcode/{id}")
  public ResponseEntity<QRCodeResponse> verifyQRCode(@PathVariable UUID id) {
    QRCode verifiedQRCode = qrCodeService.verify(id);
    return ResponseEntity.ok(this.qrCodeMapper.toDTO(verifiedQRCode));
  }

  @PostMapping("/pincode/{code}")
  public ResponseEntity<PINCodeResponse> verifyQRCode(@PathVariable String code) {
    PINCode verifiedPINCode = pinCodeService.verify(code);
    return ResponseEntity.ok(this.pinCodeMapper.toDTO(verifiedPINCode));
  }
}
