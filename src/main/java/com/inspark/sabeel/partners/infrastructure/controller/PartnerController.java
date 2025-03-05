package com.inspark.sabeel.partners.infrastructure.controller;

import static org.springframework.http.MediaType.MULTIPART_FORM_DATA_VALUE;

import com.inspark.sabeel.cloudstorage.domain.model.Blob;
import com.inspark.sabeel.partners.domain.model.Partner;
import com.inspark.sabeel.partners.domain.port.input.PartnerUseCases;
import com.inspark.sabeel.partners.infrastructure.dto.request.AddPartnerDto;
import com.inspark.sabeel.partners.infrastructure.dto.request.UpdatePartnerDto;
import com.inspark.sabeel.partners.infrastructure.dto.response.PartnerResponseDto;
import com.inspark.sabeel.partners.infrastructure.mapper.PartnerMapper;
import com.inspark.sabeel.shared.pagination.CustomPage;
import com.inspark.sabeel.shared.pagination.PageMapper;
import com.inspark.sabeel.shared.pagination.PaginationUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/v1/partners")
@Tag(name = "Partners", description = "Partners API")
@RequiredArgsConstructor
public class PartnerController {

    private final PartnerUseCases partnerUseCases;
    private final PartnerMapper partnerMapper;

    @PostMapping(path = "", consumes = MULTIPART_FORM_DATA_VALUE)
    @Operation(
            summary = "Create a new partner",
            description = "Create a new partner by submitting partner data and uploading logo.")
    public ResponseEntity<PartnerResponseDto> save(
            @RequestPart("partnerDto") @Valid AddPartnerDto partnerDto,
            @RequestPart(value = "logo", required = false) MultipartFile logo) {
        Partner partner = partnerMapper.toModelFromAdd(partnerDto);
        Partner savedPartner = partnerUseCases.save(partner, logo);
        return ResponseEntity.ok(partnerMapper.toDto(savedPartner));
    }

    @PostMapping("/batch")
    @Operation(
            summary = "Create multiple partners",
            description = "Create multiple partners by submitting a list of partner data.")
    public ResponseEntity<List<PartnerResponseDto>> saveAll(@RequestBody @Valid List<AddPartnerDto> partnerDtos) {
        List<Partner> partners = partnerMapper.toModelsFromAdd(partnerDtos);
        List<Partner> savedPartners = partnerUseCases.saveAll(partners);
        return ResponseEntity.ok(partnerMapper.toDtos(savedPartners));
    }

    @PutMapping(path = "", consumes = MULTIPART_FORM_DATA_VALUE)
    @Operation(
            summary = "Update an existing partner",
            description = "Update an existing partner by submitting updated partner data and uploading a new logo.")
    public ResponseEntity<PartnerResponseDto> update(
            @RequestPart("partnerDto") @Valid UpdatePartnerDto partnerDto,
            @RequestPart(value = "logo", required = false) MultipartFile logo) {
        Partner partner = partnerMapper.toModelFromUpdate(partnerDto);
        Partner updatedPartner = partnerUseCases.update(partner, logo);
        return ResponseEntity.ok(partnerMapper.toDto(updatedPartner));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a partner by ID", description = "Delete a partner by providing the partner's ID.")
    public ResponseEntity<Void> deleteById(@PathVariable UUID id) {
        partnerUseCases.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Find a partner by ID",
            description = "Retrieve a partner's details by providing the partner's ID.")
    public ResponseEntity<PartnerResponseDto> findById(@PathVariable UUID id) {
        Partner partner = partnerUseCases.findById(id);
        return ResponseEntity.ok(partnerMapper.toDto(partner));
    }

    @GetMapping
    @Operation(
            summary = "Find all partners with pagination",
            description = "Retrieve a paginated list of partners with optional search and sorting parameters.")
    public ResponseEntity<CustomPage<PartnerResponseDto>> findAllPaginated(
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "") String search,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "id", required = false) String sort,
            @RequestParam(defaultValue = "ASC") String sortDirection) {
        Pageable pageable = PaginationUtils.createPageable(page, size, sort, sortDirection);
        Page<PartnerResponseDto> partners =
                partnerUseCases.findAllPaginated(search, pageable).map(partnerMapper::toDto);
        return ResponseEntity.ok(PageMapper.toCustomPage(partners));
    }

    @GetMapping("/all")
    @Operation(summary = "Find all partners", description = "Retrieve a list of all partners.")
    public ResponseEntity<List<PartnerResponseDto>> findAll() {
        List<Partner> partners = partnerUseCases.findAll();
        return ResponseEntity.ok(partnerMapper.toDtos(partners));
    }

    @PutMapping(path = "/{id}/logo", consumes = MULTIPART_FORM_DATA_VALUE)
    @Operation(
            summary = "Update a partner's logo",
            description = "Update a partner's logo by providing the partner's ID and the new logo file.")
    public ResponseEntity<Blob> updateLogo(@PathVariable UUID id, @RequestParam MultipartFile file) {
        Blob updatedLogo = partnerUseCases.updateLogo(id, file);
        return ResponseEntity.ok(updatedLogo);
    }

    @DeleteMapping("/{id}/logo")
    @Operation(
            summary = "Delete a partner's logo",
            description = "Delete a partner's logo by providing the partner's ID.")
    public ResponseEntity<Boolean> deleteLogo(@PathVariable UUID id) {
        Boolean result = partnerUseCases.deleteLogo(id);
        return ResponseEntity.ok(result);
    }
}
