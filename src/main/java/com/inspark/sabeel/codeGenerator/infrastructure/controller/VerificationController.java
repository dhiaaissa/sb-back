package com.inspark.sabeel.codeGenerator.infrastructure.controller;

import com.inspark.sabeel.codeGenerator.domain.model.Code;
import com.inspark.sabeel.codeGenerator.domain.service.CodeService;
import com.inspark.sabeel.codeGenerator.infrastructure.dto.response.CodeResponse;
import com.inspark.sabeel.codeGenerator.infrastructure.mapper.CodeMapper;
import com.inspark.sabeel.codeGenerator.infrastructure.validation.ValidCode;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/verify")
@RequiredArgsConstructor
public class VerificationController {

    private final CodeService codeService;
    private final CodeMapper codeMapper;

    @PostMapping("/code/{code}")
    public ResponseEntity<CodeResponse> verify(@PathVariable @ValidCode String code) {
        Code verifiedCode = codeService.verifyCode(code);
        return ResponseEntity.ok(this.codeMapper.toDTO(verifiedCode));
    }
}