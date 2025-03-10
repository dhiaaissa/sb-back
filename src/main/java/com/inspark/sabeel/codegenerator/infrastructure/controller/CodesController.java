package com.inspark.sabeel.codegenerator.infrastructure.controller;

import com.inspark.sabeel.codegenerator.domain.model.Code;
import com.inspark.sabeel.codegenerator.domain.port.input.CodeUseCase;
import com.inspark.sabeel.codegenerator.infrastructure.dto.request.ExtendCodeRequest;
import com.inspark.sabeel.codegenerator.infrastructure.dto.request.GenerateRequest;
import com.inspark.sabeel.codegenerator.infrastructure.dto.response.CodeResponse;
import com.inspark.sabeel.codegenerator.infrastructure.mapper.CodeMapper;
import com.inspark.sabeel.shared.pagination.CustomPage;
import com.inspark.sabeel.shared.pagination.PageMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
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
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/codes")
@RequiredArgsConstructor
@Tag(name = "Codes", description = "Endpoints for managing QR codes")
public class CodesController {

    private final CodeUseCase codeuseCases;
    private final CodeMapper codeMapper;

    @GetMapping("/all")
    @Operation(summary = "Get all codes (paginated)", description = "Retrieves all QR codes with pagination.")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "200",
                        description = "Successful retrieval",
                        content =
                                @Content(
                                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                                        schema = @Schema(implementation = CustomPage.class))),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<CustomPage<CodeResponse>> getAllCodes(
            @Parameter(description = "Page number (starting from 0)", example = "0") @RequestParam(defaultValue = "0")
                    int page,
            @Parameter(description = "Page size", example = "10") @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Code> codes = codeuseCases.findAll(pageable);
        Page<CodeResponse> response = codes.map(codeMapper::toDTO);
        return ResponseEntity.ok(PageMapper.toCustomPage(response));
    }

    @GetMapping("/user/{userId}")
    @Operation(summary = "Get user codes", description = "Retrieves all QR codes linked to a specific user.")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "200",
                        description = "Successful retrieval",
                        content =
                                @Content(
                                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                                        schema = @Schema(implementation = CodeResponse.class))),
                @ApiResponse(responseCode = "404", description = "User not found", content = @Content),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<List<CodeResponse>> getUserCodes(
            @Parameter(description = "User ID to filter codes by", required = true) @PathVariable UUID userId) {
        List<Code> codes = codeuseCases.findCodesByUserId(userId);
        List<CodeResponse> response = codes.stream().map(codeMapper::toDTO).collect(Collectors.toList());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/stats")
    @Operation(summary = "Get QR code statistics", description = "Retrieves statistics about QR codes usage.")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "200",
                        description = "Successful retrieval",
                        content =
                                @Content(
                                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                                        schema = @Schema(implementation = Map.class))),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<Map<String, Object>> getStats() {
        return ResponseEntity.ok(codeuseCases.getQrCodesStats());
    }

    @PostMapping("/generate/{validityPeriodInMonths}")
    @Operation(
            summary = "Generate single QR code",
            description = "Generates a new QR code with a specified validity period.")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "200",
                        description = "Code generated successfully",
                        content =
                                @Content(
                                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                                        schema = @Schema(implementation = CodeResponse.class))),
                @ApiResponse(responseCode = "400", description = "Invalid validity period", content = @Content),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<CodeResponse> createCode(
            @Parameter(description = "Validity period in months (minimum 1)", example = "1", required = true)
                    @PathVariable
                    @Min(1)
                    Short validityPeriodInMonths) {
        Code createdCode = codeuseCases.generateQRCode(validityPeriodInMonths);
        CodeResponse response = codeMapper.toDTO(createdCode);
        return ResponseEntity.ok(response);
    }

    @PostMapping()
    @Operation(
            summary = "Generate bulk QR codes",
            description = "Generates multiple QR codes with the same validity period.")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "200",
                        description = "Codes generated successfully",
                        content =
                                @Content(
                                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                                        schema = @Schema(implementation = CodeResponse.class))),
                @ApiResponse(responseCode = "400", description = "Invalid request body", content = @Content),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<List<CodeResponse>> createCodes(@RequestBody @Valid GenerateRequest request) {
        List<Code> createdCodes = codeuseCases.generateBulk(request.amount(), request.validityPeriodInMonths());

        List<CodeResponse> response =
                createdCodes.stream().map(codeMapper::toDTO).collect(Collectors.toList());

        return ResponseEntity.ok(response);
    }

    @PostMapping("/verify/{code}")
    @Operation(summary = "Verify QR code", description = "Verifies if a QR code is valid and active.")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "200",
                        description = "Code verification successful",
                        content =
                                @Content(
                                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                                        schema = @Schema(implementation = CodeResponse.class))),
                @ApiResponse(responseCode = "404", description = "Code not found or invalid", content = @Content),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<CodeResponse> verify(
            @Parameter(description = "Code to be verified", required = true) @PathVariable String code) {
        Code verifiedCode = codeuseCases.verifyCode(code);
        return ResponseEntity.ok(this.codeMapper.toDTO(verifiedCode));
    }

    @PostMapping("/link/{code}/{userId}")
    @Operation(summary = "Link QR code to user", description = "Links a QR code to a specific user.")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "200",
                        description = "Code linked successfully",
                        content =
                                @Content(
                                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                                        schema = @Schema(implementation = CodeResponse.class))),
                @ApiResponse(responseCode = "404", description = "Code or User not found", content = @Content),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<CodeResponse> link(
            @Parameter(description = "Code to be linked", required = true) @PathVariable String code,
            @Parameter(description = "User ID to link the code to", required = true) @PathVariable UUID userId) {
        Code linkedCode = codeuseCases.linkCode(code, userId);
        return ResponseEntity.ok(this.codeMapper.toDTO(linkedCode));
    }

    @PostMapping("/extend")
    @Operation(summary = "Extend QR code validity", description = "Extends the validity duration of a QR code.")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "200",
                        description = "Code validity extended successfully",
                        content =
                                @Content(
                                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                                        schema = @Schema(implementation = CodeResponse.class))),
                @ApiResponse(responseCode = "400", description = "Invalid request body", content = @Content),
                @ApiResponse(responseCode = "404", description = "Code not found", content = @Content),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<CodeResponse> extend(@RequestBody @Valid ExtendCodeRequest request) {
        Code extendedCode = codeuseCases.extendCodeDuration(request.codeId(), request.validityPeriodInMonths());
        return ResponseEntity.ok(this.codeMapper.toDTO(extendedCode));
    }
}
