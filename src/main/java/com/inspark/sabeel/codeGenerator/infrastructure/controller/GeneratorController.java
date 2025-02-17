package com.inspark.sabeel.codeGenerator.infrastructure.controller;

import com.inspark.sabeel.codeGenerator.domain.model.Code;
import com.inspark.sabeel.codeGenerator.domain.service.CodeService;
import com.inspark.sabeel.codeGenerator.infrastructure.dto.request.GenerateRequest;
import com.inspark.sabeel.codeGenerator.infrastructure.dto.response.CodeResponse;
import com.inspark.sabeel.codeGenerator.infrastructure.mapper.CodeMapper;
import com.inspark.sabeel.codeGenerator.infrastructure.validation.ValidAmount;
import com.inspark.sabeel.codeGenerator.infrastructure.validation.ValidMonth;
import com.inspark.sabeel.shared.pagination.CustomPage;
import com.inspark.sabeel.shared.pagination.PageMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/generate")
@RequiredArgsConstructor
public class GeneratorController {

    private final CodeService codeService;
    private final CodeMapper codeMapper;

    @PostMapping("/code/{month}")
    public ResponseEntity<CodeResponse> createCode(@PathVariable @ValidMonth Integer month) {
        Code createdCode = codeService.generateQRCode(month);
        CodeResponse response = codeMapper.toDTO(createdCode);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/codes")
    public ResponseEntity<List<CodeResponse>> createCodes(@RequestBody @ValidAmount @ValidMonth GenerateRequest request) {
        List<Code> createdCodes = codeService.generateBulk(request.amount(), request.month());

        List<CodeResponse> response =
                createdCodes.stream().map(codeMapper::toDTO).collect(Collectors.toList());

        return ResponseEntity.ok(response);
    }

    @GetMapping("/codes/all")
    public ResponseEntity<CustomPage<CodeResponse>> getAllCodes(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Code> codes = codeService.findAll(pageable);
        Page<CodeResponse> response = codes.map(codeMapper::toDTO);
        return ResponseEntity.ok(PageMapper.toCustomPage(response));
    }
}