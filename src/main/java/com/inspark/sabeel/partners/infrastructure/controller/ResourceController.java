package com.inspark.sabeel.partners.infrastructure.controller;

import com.inspark.sabeel.partners.domain.enums.ResourceType;
import com.inspark.sabeel.partners.domain.enums.resources.SocialSupportType;
import com.inspark.sabeel.partners.domain.model.FinancialSupport;
import com.inspark.sabeel.partners.domain.model.PsychologicalSupport;
import com.inspark.sabeel.partners.domain.model.Resource;
import com.inspark.sabeel.partners.domain.model.SocialSupport;
import com.inspark.sabeel.partners.domain.port.input.ResourceUseCases;
import com.inspark.sabeel.partners.infrastructure.dto.request.resources.AddFinancialSupportDto;
import com.inspark.sabeel.partners.infrastructure.dto.request.resources.AddPsychologicalSupportDto;
import com.inspark.sabeel.partners.infrastructure.dto.request.resources.AddSocialSupportDto;
import com.inspark.sabeel.partners.infrastructure.dto.response.resources.FinancialSupportResponseDto;
import com.inspark.sabeel.partners.infrastructure.dto.response.resources.PsychologicalSupportResponseDto;
import com.inspark.sabeel.partners.infrastructure.dto.response.resources.SocialSupportResponseDto;
import com.inspark.sabeel.partners.infrastructure.mapper.ResourceMapper;
import com.inspark.sabeel.shared.pagination.CustomPage;
import com.inspark.sabeel.shared.pagination.PageMapper;
import com.inspark.sabeel.shared.pagination.PaginationUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/resources")
@Tag(
        name = "Resources",
        description =
                "API for managing various types of resources, including Social Support, Financial Support, and Psychological Support. This controller provides endpoints for creating, updating, deleting, and retrieving resources, as well as grouping resources by type and searching for specific resources.")
@RequiredArgsConstructor
public class ResourceController {
    private static final String SOCIAL_SUPPORT = "SOCIAL_SUPPORT";
    private static final String FINANCIAL_SUPPORT = "FINANCIAL_SUPPORT";
    private static final String PSYCHOLOGICAL_SUPPORT = "PSYCHOLOGICAL_SUPPORT";
    private final ResourceUseCases resourceUseCases;
    private final ResourceMapper resourceMapper;

    @PostMapping("/social-support")
    @Operation(
            summary = "Create a new social support resource",
            description = "Create a new social support resource by submitting social support data.")
    public ResponseEntity<SocialSupportResponseDto> createSocialSupport(
            @Valid @RequestBody AddSocialSupportDto addSocialSupportDto) {
        SocialSupport socialSupport = resourceMapper.toSocialSupportFromAdd(addSocialSupportDto);
        Resource resource = resourceUseCases.create(socialSupport, addSocialSupportDto.partnerId());
        if (resource instanceof SocialSupport savedSocialSupport) {
            return ResponseEntity.ok(resourceMapper.toSocialSupportDto(savedSocialSupport));
        }
        return ResponseEntity.badRequest().build();
    }

    @PatchMapping("/social-support")
    @Operation(
            summary = "Update a social support resource",
            description = "Update a social support resource by submitting social support data.")
    public ResponseEntity<SocialSupportResponseDto> updateSocialSupport(
            @Valid @RequestBody AddSocialSupportDto addSocialSupportDto) {
        SocialSupport socialSupport = resourceMapper.toSocialSupportFromAdd(addSocialSupportDto);
        Resource resource = resourceUseCases.update(socialSupport, addSocialSupportDto.partnerId());
        if (resource instanceof SocialSupport savedSocialSupport) {
            return ResponseEntity.ok(resourceMapper.toSocialSupportDto(savedSocialSupport));
        }
        return ResponseEntity.badRequest().build();
    }

    @PostMapping("/financial-support")
    @Operation(
            summary = "Create a new financial support resource",
            description = "Create a new financial support resource by submitting financial support data.")
    public ResponseEntity<FinancialSupportResponseDto> createFinancialSupport(
            @Valid @RequestBody AddFinancialSupportDto addFinancialSupportDto) {
        FinancialSupport financialSupport = resourceMapper.toFinancialSupportFromAdd(addFinancialSupportDto);
        Resource resource = resourceUseCases.create(financialSupport, addFinancialSupportDto.partnerId());
        if (resource instanceof FinancialSupport savedFinancialSupport) {
            return ResponseEntity.ok(resourceMapper.toFinancialSupportResponseDto(savedFinancialSupport));
        }
        return ResponseEntity.badRequest().build();
    }

    @PatchMapping("/financial-support")
    @Operation(
            summary = "Update a financial support resource",
            description = "Update a financial support resource by submitting financial support data.")
    public ResponseEntity<FinancialSupportResponseDto> updateFinancialSupport(
            @Valid @RequestBody AddFinancialSupportDto addFinancialSupportDto) {
        FinancialSupport financialSupport = resourceMapper.toFinancialSupportFromAdd(addFinancialSupportDto);
        Resource resource = resourceUseCases.update(financialSupport, addFinancialSupportDto.partnerId());
        if (resource instanceof FinancialSupport savedFinancialSupport) {
            return ResponseEntity.ok(resourceMapper.toFinancialSupportResponseDto(savedFinancialSupport));
        }
        return ResponseEntity.badRequest().build();
    }

    @PostMapping("/psychological-support")
    @Operation(
            summary = "Create a new psychological support resource",
            description = "Create a new psychological support resource by submitting psychological support data.")
    public ResponseEntity<PsychologicalSupportResponseDto> createPsychologicalSupport(
            @Valid @RequestBody AddPsychologicalSupportDto addPsychologicalSupportDto) {
        PsychologicalSupport psychologicalSupport =
                resourceMapper.toPsychologicalSupportFromAdd(addPsychologicalSupportDto);
        Resource resource = resourceUseCases.create(psychologicalSupport, addPsychologicalSupportDto.partnerId());
        if (resource instanceof PsychologicalSupport savedPsychologicalSupport) {
            return ResponseEntity.ok(resourceMapper.toPsychologicalSupportResponseDto(savedPsychologicalSupport));
        }
        return ResponseEntity.badRequest().build();
    }

    @PatchMapping("/psychological-support")
    @Operation(
            summary = "Update a psychological support resource",
            description = "Update a psychological support resource by submitting psychological support data.")
    public ResponseEntity<PsychologicalSupportResponseDto> updatePsychologicalSupport(
            @Valid @RequestBody AddPsychologicalSupportDto addPsychologicalSupportDto) {
        PsychologicalSupport psychologicalSupport =
                resourceMapper.toPsychologicalSupportFromAdd(addPsychologicalSupportDto);
        Resource resource = resourceUseCases.update(psychologicalSupport, addPsychologicalSupportDto.partnerId());
        if (resource instanceof PsychologicalSupport savedPsychologicalSupport) {
            return ResponseEntity.ok(resourceMapper.toPsychologicalSupportResponseDto(savedPsychologicalSupport));
        }
        return ResponseEntity.badRequest().build();
    }

    @GetMapping("/social-support/{id}")
    @Operation(
            summary = "Retrieve a social support by ID",
            description = "Retrieve a social support by its unique identifier.")
    public ResponseEntity<SocialSupportResponseDto> getSocialSupportById(@PathVariable UUID id) {
        Resource resource = resourceUseCases.getById(id, SOCIAL_SUPPORT);
        return ResponseEntity.ok(resourceMapper.toSocialSupportDto((SocialSupport) resource));
    }

    @GetMapping("/financial-support/{id}")
    @Operation(
            summary = "Retrieve a financial support by ID",
            description = "Retrieve a financial support by its unique identifier.")
    public ResponseEntity<FinancialSupportResponseDto> getFinancialSupportById(@PathVariable UUID id) {
        Resource resource = resourceUseCases.getById(id, FINANCIAL_SUPPORT);
        return ResponseEntity.ok(resourceMapper.toFinancialSupportResponseDto((FinancialSupport) resource));
    }

    @GetMapping("/psychological-support/{id}")
    @Operation(
            summary = "Retrieve a psychological support by ID",
            description = "Retrieve a psychological support by its unique identifier.")
    public ResponseEntity<PsychologicalSupportResponseDto> getPsychologicalSupportById(@PathVariable UUID id) {
        Resource resource = resourceUseCases.getById(id, PSYCHOLOGICAL_SUPPORT);
        return ResponseEntity.ok(resourceMapper.toPsychologicalSupportResponseDto((PsychologicalSupport) resource));
    }

    @DeleteMapping("/{type}/{id}")
    @Operation(summary = "Delete a resource by ID", description = "Delete a resource by its unique identifier.")
    public ResponseEntity<Void> deleteById(@PathVariable UUID id, @PathVariable ResourceType type) {
        resourceUseCases.deleteById(id, String.valueOf(type));
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/all")
    @Operation(summary = "Delete all resources", description = "Delete all resources.")
    public ResponseEntity<Void> deleteAll() {
        resourceUseCases.deleteAll();
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/grouped/all")
    @Operation(
            summary = "Group resources by type",
            description = "Group resources by type, returning a list of resources for each type.")
    public ResponseEntity<Map<String, List<Resource>>> getGrouped() {
        return ResponseEntity.ok(resourceUseCases.getAllByTypeGrouped());
    }

    @GetMapping("/page/social-support")
    @Operation(
            summary = "Retrieve a paginated list of social support resources",
            description = "Retrieve a paginated list of social support resources based on a search query.")
    public ResponseEntity<CustomPage<SocialSupportResponseDto>> getSocialSupportPaginated(
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "") String search,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "id", required = false) String sort,
            @RequestParam(defaultValue = "ASC") String sortDirection,
            @RequestParam(defaultValue = "type") SocialSupportType type) {
        Pageable pageable = PaginationUtils.createPageable(page, size, sort, sortDirection);
        Page<SocialSupportResponseDto> socialSupports = resourceUseCases
                .findAllSocialSupportPaginated(search, pageable, type)
                .map(resourceMapper::toSocialSupportDto);
        return ResponseEntity.ok(PageMapper.toCustomPage(socialSupports));
    }

    @GetMapping("/page/financial-support")
    @Operation(
            summary = "Retrieve a paginated list of financial support resources",
            description = "Retrieve a paginated list of financial support resources based on a search query.")
    public ResponseEntity<CustomPage<FinancialSupportResponseDto>> getFinancialSupportPaginated(
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "") String search,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "id", required = false) String sort,
            @RequestParam(defaultValue = "ASC") String sortDirection) {
        Pageable pageable = PaginationUtils.createPageable(page, size, sort, sortDirection);
        Page<FinancialSupportResponseDto> financialSupports = resourceUseCases
                .findAllFinancialSupportPaginated(search, pageable)
                .map(resourceMapper::toFinancialSupportResponseDto);
        return ResponseEntity.ok(PageMapper.toCustomPage(financialSupports));
    }

    @GetMapping("/page/psychological-support")
    @Operation(
            summary = "Retrieve a paginated list of psychological support resources",
            description = "Retrieve a paginated list of psychological support resources based on a search query.")
    public ResponseEntity<CustomPage<PsychologicalSupportResponseDto>> getPsychologicalSupportPaginated(
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "") String search,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "id", required = false) String sort,
            @RequestParam(defaultValue = "ASC") String sortDirection) {
        Pageable pageable = PaginationUtils.createPageable(page, size, sort, sortDirection);
        Page<PsychologicalSupportResponseDto> psychologicalSupports = resourceUseCases
                .findAllPsychologicalSupportPaginated(search, pageable)
                .map(resourceMapper::toPsychologicalSupportResponseDto);
        return ResponseEntity.ok(PageMapper.toCustomPage(psychologicalSupports));
    }

    @GetMapping("/grouped/{partnerId}")
    @Operation(
            summary = "Group resources by type for a specific partner",
            description =
                    "Group resources by type for a specific partner, returning a list of resources for each type.")
    public ResponseEntity<Map<String, List<Resource>>> getGroupedByPartnerId(@PathVariable UUID partnerId) {
        return ResponseEntity.ok(resourceUseCases.getAllByPartnerId(partnerId));
    }
}
