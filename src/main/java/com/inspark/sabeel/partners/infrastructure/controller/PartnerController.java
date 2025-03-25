package com.inspark.sabeel.partners.infrastructure.controller;

import static org.springframework.http.MediaType.MULTIPART_FORM_DATA_VALUE;

import com.inspark.sabeel.cloudstorage.domain.model.Blob;
import com.inspark.sabeel.partners.domain.model.Partner;
import com.inspark.sabeel.partners.domain.model.PartnerProjection;
import com.inspark.sabeel.partners.domain.port.input.PartnerUseCases;
import com.inspark.sabeel.partners.infrastructure.dto.request.AddPartnerDto;
import com.inspark.sabeel.partners.infrastructure.dto.request.UpdatePartnerDto;
import com.inspark.sabeel.partners.infrastructure.dto.response.PartnerResponseDto;
import com.inspark.sabeel.partners.infrastructure.mapper.PartnerMapper;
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
import jakarta.validation.Valid;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/v1/partners")
@Tag(name = "Partners", description = "API for managing partners")
@RequiredArgsConstructor
public class PartnerController {

    private final PartnerUseCases partnerUseCases;
    private final PartnerMapper partnerMapper;

    @PostMapping(path = "", consumes = MULTIPART_FORM_DATA_VALUE)
    @Operation(summary = "Create a new partner", description = "Creates a new partner with logo upload.")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "200",
                        description = "Partner created successfully",
                        content =
                                @Content(
                                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                                        schema = @Schema(implementation = PartnerResponseDto.class))),
                @ApiResponse(responseCode = "400", description = "Invalid input data", content = @Content),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<PartnerResponseDto> save(
            @Parameter(description = "Partner details in JSON format") @RequestPart("partnerDto") @Valid
                    AddPartnerDto partnerDto,
            @Parameter(description = "Logo image file (optional)") @RequestPart(value = "logo", required = false)
                    MultipartFile logo) {
        Partner partner = partnerMapper.toModelFromAdd(partnerDto);
        Partner savedPartner = partnerUseCases.save(partner, logo);
        return ResponseEntity.ok(partnerMapper.toDto(savedPartner));
    }

    @PutMapping(path = "", consumes = MULTIPART_FORM_DATA_VALUE)
    @Operation(summary = "Update an existing partner", description = "Updates an existing partner's details and logo.")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "200",
                        description = "Partner updated successfully",
                        content =
                                @Content(
                                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                                        schema = @Schema(implementation = PartnerResponseDto.class))),
                @ApiResponse(responseCode = "400", description = "Invalid input data", content = @Content),
                @ApiResponse(responseCode = "404", description = "Partner not found", content = @Content),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<PartnerResponseDto> update(
            @Parameter(description = "Updated partner details in JSON format") @RequestPart("partnerDto") @Valid
                    UpdatePartnerDto partnerDto,
            @Parameter(description = "New logo image file (optional)") @RequestPart(value = "logo", required = false)
                    MultipartFile logo) {
        Partner partner = partnerMapper.toModelFromUpdate(partnerDto);
        Partner updatedPartner = partnerUseCases.update(partner, logo);
        return ResponseEntity.ok(partnerMapper.toDto(updatedPartner));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a partner", description = "Deletes a partner by their ID.")
    @ApiResponses(
            value = {
                @ApiResponse(responseCode = "204", description = "Partner deleted successfully"),
                @ApiResponse(responseCode = "404", description = "Partner not found", content = @Content),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<Void> deleteById(
            @Parameter(description = "ID of the partner to be deleted", required = true) @PathVariable UUID id) {
        partnerUseCases.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get partner by ID", description = "Retrieves a partner's details by their ID.")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "200",
                        description = "Successful retrieval",
                        content =
                                @Content(
                                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                                        schema = @Schema(implementation = PartnerResponseDto.class))),
                @ApiResponse(responseCode = "404", description = "Partner not found", content = @Content),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<PartnerResponseDto> findById(
            @Parameter(description = "ID of the partner to be retrieved", required = true) @PathVariable UUID id) {
        Partner partner = partnerUseCases.findById(id);
        return ResponseEntity.ok(partnerMapper.toDto(partner));
    }

    @GetMapping("/by-city")
    @Operation(
            summary = "Get all partners paginated filtered by city",
            description = "Retrieves partners with pagination, filtered by city, and sorting.")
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
    public ResponseEntity<CustomPage<PartnerResponseDto>> findAllPaginatedByCity(
            @Parameter(description = "Page size", example = "10") @RequestParam(defaultValue = "10") int size,
            @Parameter(description = "Search term") @RequestParam(defaultValue = "") String city,
            @Parameter(description = "Page number (starting from 0)", example = "0") @RequestParam(defaultValue = "0")
                    int page,
            @Parameter(description = "Sort field", example = "id") @RequestParam(defaultValue = "id", required = false)
                    String sort,
            @Parameter(description = "Sort direction (ASC or DESC)", example = "ASC")
                    @RequestParam(defaultValue = "ASC")
                    String sortDirection) {
        Pageable pageable = PaginationUtils.createPageable(page, size, sort, sortDirection);
        Page<PartnerResponseDto> partners =
                partnerUseCases.findAllPaginatedByCity(city, pageable).map(partnerMapper::toDto);
        return ResponseEntity.ok(PageMapper.toCustomPage(partners));
    }

    @GetMapping
    @Operation(
            summary = "Get all partners paginated",
            description = "Retrieves partners with pagination, search, and sorting.")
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
    public ResponseEntity<CustomPage<PartnerResponseDto>> findAllPaginated(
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
        Page<PartnerResponseDto> partners =
                partnerUseCases.findAllPaginated(search, pageable).map(partnerMapper::toDto);
        return ResponseEntity.ok(PageMapper.toCustomPage(partners));
    }

    @GetMapping("/all")
    @Operation(summary = "Get all partners", description = "Retrieves a list of all partners without pagination.")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "200",
                        description = "Successful retrieval",
                        content =
                                @Content(
                                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                                        schema = @Schema(implementation = PartnerResponseDto.class))),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<List<PartnerResponseDto>> findAll() {
        List<Partner> partners = partnerUseCases.findAll();
        return ResponseEntity.ok(partnerMapper.toDtos(partners));
    }

    @GetMapping("/all/summary")
    public ResponseEntity<List<PartnerProjection>> findAllProjectedBy() {
        List<PartnerProjection> partners = partnerUseCases.findAllProjectedBy();
        return ResponseEntity.ok(partners);
    }

    @PutMapping(path = "/{id}/logo", consumes = MULTIPART_FORM_DATA_VALUE)
    @Operation(summary = "Update partner logo", description = "Updates a partner's logo by partner ID.")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "200",
                        description = "Partner logo updated successfully",
                        content =
                                @Content(
                                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                                        schema = @Schema(implementation = Blob.class))),
                @ApiResponse(responseCode = "404", description = "Partner not found", content = @Content),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<Blob> updateLogo(
            @Parameter(description = "ID of the partner to update logo", required = true) @PathVariable UUID id,
            @Parameter(description = "New logo image file") @RequestParam MultipartFile file) {
        Blob updatedLogo = partnerUseCases.updateLogo(id, file);
        return ResponseEntity.ok(updatedLogo);
    }

    @DeleteMapping("/{id}/logo")
    @Operation(summary = "Delete partner logo", description = "Deletes a partner's logo by partner ID.")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "200",
                        description = "Partner logo deleted successfully",
                        content =
                                @Content(
                                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                                        schema = @Schema(implementation = Boolean.class))),
                @ApiResponse(responseCode = "404", description = "Partner not found", content = @Content),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<Boolean> deleteLogo(
            @Parameter(description = "ID of the partner to delete logo", required = true) @PathVariable UUID id) {
        Boolean result = partnerUseCases.deleteLogo(id);
        return ResponseEntity.ok(result);
    }
}
