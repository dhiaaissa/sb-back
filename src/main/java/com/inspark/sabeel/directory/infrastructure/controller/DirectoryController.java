package com.inspark.sabeel.directory.infrastructure.controller;

import com.inspark.sabeel.directory.domain.enums.DirectoryType;
import com.inspark.sabeel.directory.domain.port.input.DirectoryUseCases;
import com.inspark.sabeel.directory.infrastructure.dto.request.DirectoryRequestDto;
import com.inspark.sabeel.directory.infrastructure.dto.request.DirectoryUpdateRequest;
import com.inspark.sabeel.directory.infrastructure.dto.response.DirectoryDto;
import com.inspark.sabeel.directory.infrastructure.mapper.DirectoryMapper;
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
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/directories")
@Tag(name = "Directories (Annuaire)", description = "API for managing directories (annuaire)")
@RequiredArgsConstructor
public class DirectoryController {

    private final DirectoryUseCases directoryUseCases;
    private final DirectoryMapper directoryMapper;

    @GetMapping
    @Operation(summary = "Get all directories", description = "Retrieves a list of all directories.")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "200",
                        description = "Successful retrieval",
                        content =
                                @Content(
                                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                                        schema = @Schema(implementation = DirectoryDto.class))),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<List<DirectoryDto>> findAll(
            @Parameter(description = "Directory type") @RequestParam(required = false) DirectoryType type) {
        List<DirectoryDto> directories = this.directoryUseCases.findAll(type).stream()
                .map(directoryMapper::toDto)
                .toList();
        return ResponseEntity.ok(directories);
    }

    @GetMapping("/page")
    @Operation(
            summary = "Get all directories paginated",
            description = "Retrieves directories with pagination support.")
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
    public ResponseEntity<CustomPage<DirectoryDto>> findAllPaginated(
            @Parameter(description = "Page size", example = "10") @RequestParam(defaultValue = "10") int size,
            @Parameter(description = "Search term") @RequestParam(defaultValue = "") String search,
            @Parameter(description = "Page number (starting from 0)", example = "0") @RequestParam(defaultValue = "0")
                    int page,
            @Parameter(description = "Sort field", example = "id") @RequestParam(defaultValue = "id", required = false)
                    String sort,
            @Parameter(description = "Sort direction (ASC or DESC)", example = "ASC")
                    @RequestParam(defaultValue = "ASC")
                    String sortDirection,
            @Parameter(description = "Directory type") @RequestParam(required = false) DirectoryType type) {

        Pageable pageable = PaginationUtils.createPageable(page, size, sort, sortDirection);

        Page<DirectoryDto> directories =
                this.directoryUseCases.findAll(pageable, search, type).map(directoryMapper::toDto);
        return ResponseEntity.ok(PageMapper.toCustomPage(directories));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get directory by ID", description = "Retrieves a specific directory by their ID.")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "200",
                        description = "Successful retrieval",
                        content =
                                @Content(
                                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                                        schema = @Schema(implementation = DirectoryDto.class))),
                @ApiResponse(responseCode = "404", description = "Psychologist not found", content = @Content),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<DirectoryDto> findById(
            @Parameter(description = "ID of the directory to be retrieved", required = true) @PathVariable UUID id) {
        return new ResponseEntity<>(directoryMapper.toDto(directoryUseCases.findById(id)), HttpStatus.OK);
    }

    @PostMapping
    @Operation(summary = "Create directory", description = "Creates a new directory.")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "201",
                        description = "Psychologist created successfully",
                        content =
                                @Content(
                                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                                        schema = @Schema(implementation = DirectoryDto.class))),
                @ApiResponse(responseCode = "400", description = "Invalid input data", content = @Content),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<DirectoryDto> create(@RequestBody DirectoryRequestDto directoryDto) {
        return new ResponseEntity<>(
                directoryMapper.toDto(directoryUseCases.create(directoryMapper.toModelFromRequest(directoryDto))),
                HttpStatus.CREATED);
    }

    @PostMapping("/batch")
    @Operation(summary = "Create multiple directories", description = "Creates multiple directories in a batch.")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "201",
                        description = "Psychologists created successfully",
                        content =
                                @Content(
                                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                                        schema = @Schema(implementation = DirectoryDto.class))),
                @ApiResponse(responseCode = "400", description = "Invalid input data", content = @Content),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<List<DirectoryDto>> batchCreate(@RequestBody List<DirectoryRequestDto> directoryDtos) {
        List<DirectoryDto> directories = this.directoryUseCases
                .batchCreate(directoryDtos.stream()
                        .map(directoryMapper::toModelFromRequest)
                        .toList())
                .stream()
                .map(directoryMapper::toDto)
                .toList();
        return ResponseEntity.ok(directories);
    }

    @PutMapping
    @Operation(summary = "Update directory", description = "Updates an existing directory's details.")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "200",
                        description = "Psychologist updated successfully",
                        content =
                                @Content(
                                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                                        schema = @Schema(implementation = DirectoryDto.class))),
                @ApiResponse(responseCode = "400", description = "Invalid input data", content = @Content),
                @ApiResponse(responseCode = "404", description = "Psychologist not found", content = @Content),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<DirectoryDto> update(@RequestBody DirectoryUpdateRequest directoryDto) {
        return new ResponseEntity<>(
                directoryMapper.toDto(directoryUseCases.update(directoryMapper.toModelFromUpdateRequest(directoryDto))),
                HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete directory", description = "Deletes a directory by their ID.")
    @ApiResponses(
            value = {
                @ApiResponse(responseCode = "204", description = "Psychologist deleted successfully"),
                @ApiResponse(responseCode = "404", description = "Psychologist not found", content = @Content),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<Void> deleteById(
            @Parameter(description = "ID of the directory to be deleted", required = true) @PathVariable UUID id) {
        directoryUseCases.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/all")
    @Operation(summary = "Delete all directories", description = "Deletes all directories.")
    @ApiResponses(
            value = {
                @ApiResponse(responseCode = "204", description = "directories deleted successfully"),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<Void> deleteAll() {
        directoryUseCases.deleteAll();
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/all/grouped")
    @Operation(
            summary = "Get all directories grouped",
            description = "Retrieves a list of all directories grouped by their type.")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "200",
                        description = "Successful retrieval",
                        content =
                                @Content(
                                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                                        schema = @Schema(implementation = DirectoryDto.class))),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<Map<DirectoryType, List<DirectoryDto>>> findAllGrouped() {
        Map<DirectoryType, List<DirectoryDto>> directories = this.directoryUseCases.findAll().stream()
                .map(directoryMapper::toDto)
                .collect(Collectors.groupingBy(DirectoryDto::type));
        return ResponseEntity.ok(directories);
    }
}
