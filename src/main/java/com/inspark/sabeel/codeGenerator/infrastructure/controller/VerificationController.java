package com.inspark.sabeel.codeGenerator.infrastructure.controller;

import com.inspark.sabeel.codeGenerator.domain.model.Code;
import com.inspark.sabeel.codeGenerator.domain.port.input.CodeUseCase;
import com.inspark.sabeel.codeGenerator.infrastructure.dto.response.CodeResponse;
import com.inspark.sabeel.codeGenerator.infrastructure.mapper.CodeMapper;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/codes")
@RequiredArgsConstructor
public class VerificationController {

  private final CodeUseCase codeUseCase;
  private final CodeMapper codeMapper;

  @PostMapping("/verify/{code}")
  public ResponseEntity<CodeResponse> verify(@PathVariable String code) {
    Code verifiedCode = codeUseCase.verifyCode(code);
    return ResponseEntity.ok(this.codeMapper.toDTO(verifiedCode));
  }

  @PostMapping("/link/{code}/{userId}")
  public ResponseEntity<CodeResponse> link(@PathVariable String code, @PathVariable UUID userId) {
    Code linkedCode = codeUseCase.linkCode(code, userId);
    return ResponseEntity.ok(this.codeMapper.toDTO(linkedCode));
  }
}
