package com.inspark.sabeel.codegenerator.infrastructure.controller;

import com.inspark.sabeel.codegenerator.domain.model.Code;
import com.inspark.sabeel.codegenerator.domain.port.input.CodeUseCase;
import com.inspark.sabeel.codegenerator.infrastructure.dto.request.ExtendCodeRequest;
import com.inspark.sabeel.codegenerator.infrastructure.dto.request.GenerateRequest;
import com.inspark.sabeel.codegenerator.infrastructure.dto.response.CodeResponse;
import com.inspark.sabeel.codegenerator.infrastructure.mapper.CodeMapper;
import com.inspark.sabeel.shared.pagination.CustomPage;
import com.inspark.sabeel.shared.pagination.PageMapper;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/codes")
@RequiredArgsConstructor
public class CodesController {

    private final CodeUseCase codeuseCases;
    private final CodeMapper codeMapper;

    @GetMapping("/all")
    public ResponseEntity<CustomPage<CodeResponse>> getAllCodes(
            @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Code> codes = codeuseCases.findAll(pageable);
        Page<CodeResponse> response = codes.map(codeMapper::toDTO);
        return ResponseEntity.ok(PageMapper.toCustomPage(response));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<CodeResponse>> getUserCodes(@PathVariable UUID userId) {
        List<Code> codes = codeuseCases.findCodesByUserId(userId);
        List<CodeResponse> response = codes.stream().map(codeMapper::toDTO).collect(Collectors.toList());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getStats() {
        return ResponseEntity.ok(codeuseCases.getQrCodesStats());
    }

    @PostMapping("/generate/{validityPeriodInMonths}")
    public ResponseEntity<CodeResponse> createCode(@PathVariable @Min(1) Short validityPeriodInMonths) {
        Code createdCode = codeuseCases.generateQRCode(validityPeriodInMonths);
        CodeResponse response = codeMapper.toDTO(createdCode);
        return ResponseEntity.ok(response);
    }

    @PostMapping()
    public ResponseEntity<List<CodeResponse>> createCodes(@RequestBody @Valid GenerateRequest request) {
        List<Code> createdCodes = codeuseCases.generateBulk(request.amount(), request.validityPeriodInMonths());

        List<CodeResponse> response =
                createdCodes.stream().map(codeMapper::toDTO).collect(Collectors.toList());

        return ResponseEntity.ok(response);
    }

    @PostMapping("/verify/{code}")
    public ResponseEntity<CodeResponse> verify(@PathVariable String code) {
        Code verifiedCode = codeuseCases.verifyCode(code);
        return ResponseEntity.ok(this.codeMapper.toDTO(verifiedCode));
    }

    @PostMapping("/link/{code}/{userId}")
    public ResponseEntity<CodeResponse> link(@PathVariable String code, @PathVariable UUID userId) {
        Code linkedCode = codeuseCases.linkCode(code, userId);
        return ResponseEntity.ok(this.codeMapper.toDTO(linkedCode));
    }

    @PostMapping("/extend")
    public ResponseEntity<CodeResponse> extend(@RequestBody @Valid ExtendCodeRequest request) {
        Code extendedCode = codeuseCases.extendCodeDuration(request.codeId(), request.validityPeriodInMonths());
        return ResponseEntity.ok(this.codeMapper.toDTO(extendedCode));
    }
}
