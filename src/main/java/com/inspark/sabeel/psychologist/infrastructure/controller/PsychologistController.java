package com.inspark.sabeel.psychologist.infrastructure.controller;

import com.inspark.sabeel.psychologist.domain.port.input.PsychologistUseCases;
import com.inspark.sabeel.psychologist.infrastructure.dto.request.PsychologistRequestDto;
import com.inspark.sabeel.psychologist.infrastructure.dto.request.PsychologistUpdateRequest;
import com.inspark.sabeel.psychologist.infrastructure.dto.response.PsychologistDto;
import com.inspark.sabeel.psychologist.infrastructure.mapper.PsychologistMapper;
import com.inspark.sabeel.shared.pagination.CustomPage;
import com.inspark.sabeel.shared.pagination.PageMapper;
import com.inspark.sabeel.shared.pagination.PaginationUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/psychologists")
@Tag(name = "Psychologists", description = "API for managing psychologists")
@RequiredArgsConstructor
public class PsychologistController {

    private final PsychologistUseCases psychologistUseCases;
    private final PsychologistMapper psychologistMapper;

    @GetMapping
    @Operation(summary = "Get all psychologists", description = "Retrieves a list of all psychologists.")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "200",
                        description = "Successful retrieval",
                        content =
                                @Content(
                                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                                        schema = @Schema(implementation = PsychologistDto.class))),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<List<PsychologistDto>> findAll() {
        List<PsychologistDto> psychologists = this.psychologistUseCases.findAll().stream()
                .map(psychologistMapper::toDto)
                .toList();
        return ResponseEntity.ok(psychologists);
    }

    @GetMapping("/page")
    @Operation(
            summary = "Get all psychologists paginated",
            description = "Retrieves psychologists with pagination support.")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "200",
                        description = "Successful retrieval",
                        content =
                                @Content(
                                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                                        schema = @Schema(implementation = CustomPage.class))),
                @ApiResponse(responseCode = "400", description = "Invalid pagination parameters", content = @Content),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<CustomPage<PsychologistDto>> findAllPaginated(
            @Parameter(description = "Page size", example = "10") @RequestParam(defaultValue = "10") int size,
            @Parameter(description = "Search term") @RequestParam(defaultValue = "") String search,
            @Parameter(description = "Page number (starting from 0)", example = "0") @RequestParam(defaultValue = "0")
                    int page,
            @Parameter(description = "Sort field", example = "id") @RequestParam(defaultValue = "id", required = false)
                    String sort,
            @Parameter(description = "Sort direction (ASC or DESC)", example = "ASC")
                    @RequestParam(defaultValue = "ASC")
                    String sortDirection) {

        Pageable pageable = PaginationUtils.createPageable(page, size, sort, sortDirection);

        Page<PsychologistDto> psychologists =
                this.psychologistUseCases.findAll(pageable, search).map(psychologistMapper::toDto);
        return ResponseEntity.ok(PageMapper.toCustomPage(psychologists));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get psychologist by ID", description = "Retrieves a specific psychologist by their ID.")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "200",
                        description = "Successful retrieval",
                        content =
                                @Content(
                                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                                        schema = @Schema(implementation = PsychologistDto.class))),
                @ApiResponse(responseCode = "404", description = "Psychologist not found", content = @Content),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<PsychologistDto> findById(
            @Parameter(description = "ID of the psychologist to be retrieved", required = true) @PathVariable UUID id) {
        return new ResponseEntity<>(psychologistMapper.toDto(psychologistUseCases.findById(id)), HttpStatus.OK);
    }

    @PostMapping
    @Operation(summary = "Create psychologist", description = "Creates a new psychologist.")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "201",
                        description = "Psychologist created successfully",
                        content =
                                @Content(
                                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                                        schema = @Schema(implementation = PsychologistDto.class))),
                @ApiResponse(responseCode = "400", description = "Invalid input data", content = @Content),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<PsychologistDto> create(@RequestBody PsychologistRequestDto psychologistDto) {
        return new ResponseEntity<>(
                psychologistMapper.toDto(
                        psychologistUseCases.create(psychologistMapper.toModelFromRequest(psychologistDto))),
                HttpStatus.CREATED);
    }

    @PostMapping("/batch")
    @Operation(summary = "Create multiple psychologists", description = "Creates multiple psychologists in a batch.")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "201",
                        description = "Psychologists created successfully",
                        content =
                                @Content(
                                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                                        schema = @Schema(implementation = PsychologistDto.class))),
                @ApiResponse(responseCode = "400", description = "Invalid input data", content = @Content),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<List<PsychologistDto>> batchCreate(
            @RequestBody List<PsychologistRequestDto> psychologistDtos) {
        List<PsychologistDto> psychologists = this.psychologistUseCases
                .batchCreate(psychologistDtos.stream()
                        .map(psychologistMapper::toModelFromRequest)
                        .toList())
                .stream()
                .map(psychologistMapper::toDto)
                .toList();
        return ResponseEntity.ok(psychologists);
    }

    @PutMapping
    @Operation(summary = "Update psychologist", description = "Updates an existing psychologist's details.")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "200",
                        description = "Psychologist updated successfully",
                        content =
                                @Content(
                                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                                        schema = @Schema(implementation = PsychologistDto.class))),
                @ApiResponse(responseCode = "400", description = "Invalid input data", content = @Content),
                @ApiResponse(responseCode = "404", description = "Psychologist not found", content = @Content),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<PsychologistDto> update(@RequestBody PsychologistUpdateRequest psychologistDto) {
        return new ResponseEntity<>(
                psychologistMapper.toDto(
                        psychologistUseCases.update(psychologistMapper.toModelFromUpdateRequest(psychologistDto))),
                HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete psychologist", description = "Deletes a psychologist by their ID.")
    @ApiResponses(
            value = {
                @ApiResponse(responseCode = "204", description = "Psychologist deleted successfully"),
                @ApiResponse(responseCode = "404", description = "Psychologist not found", content = @Content),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<Void> deleteById(
            @Parameter(description = "ID of the psychologist to be deleted", required = true) @PathVariable UUID id) {
        psychologistUseCases.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
