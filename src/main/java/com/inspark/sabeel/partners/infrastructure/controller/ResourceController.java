package com.inspark.sabeel.partners.infrastructure.controller;

import static com.inspark.sabeel.partners.domain.enums.ResourceType.*;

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
import com.inspark.sabeel.utils.AuthUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

import java.util.List;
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
    private final ResourceUseCases resourceUseCases;
    private final ResourceMapper resourceMapper;

    @GetMapping("/psychological-support/recommended")
    @Operation(
            summary = "Retrieve recommended psychological support resources",
            description = "Retrieve recommended psychological support resources based on the user's profile and needs.")
    public ResponseEntity<CustomPage<PsychologicalSupportResponseDto>> getRecommendedPsychologicalSupport(
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "id", required = false) String sort,
            @RequestParam(defaultValue = "ASC") String sortDirection) {
        Pageable pageable = PaginationUtils.createPageable(page, size, sort, sortDirection);
        UUID userId = AuthUtils.getCurrentAuthenticatedUserId();
        Page<PsychologicalSupportResponseDto> psychologicalSupports = resourceUseCases
                .getRecommendedPsychologicalSupport(userId, pageable)
                .map(resourceMapper::toPsychologicalSupportResponseDto);
        return ResponseEntity.ok(PageMapper.toCustomPage(psychologicalSupports));
    }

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
        resourceUseCases.deleteById(id, type);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/all")
    @Operation(summary = "Delete all resources", description = "Delete all resources.")
    public ResponseEntity<Void> deleteAll() {
        resourceUseCases.deleteAll();
        return ResponseEntity.noContent().build();
    }

    //  @GetMapping("/grouped/all")
    //  @Operation(
    //      summary = "Group resources by type",
    //      description = "Group resources by type, returning a list of resources for each type.")
    //  public ResponseEntity<Map<String, List<Resource>>> getGrouped() {
    //    return ResponseEntity.ok(resourceUseCases.getAllByTypeGrouped());
    //  }

    @GetMapping("/social-support/nearby")
    @Operation(
            summary = "Find nearby resources",
            description = " Find nearby resources based on the user's current location.")
    public ResponseEntity<CustomPage<SocialSupportResponseDto>> findNearbySocialSupport(
            @Parameter(description = "Current latitude of the user", example = "37.7749")
                    @RequestParam(required = false)
                    Double currentLatitude,
            @Parameter(description = "Current longitude of the user", example = "-122.4194")
                    @RequestParam(required = false)
                    Double currentLongitude,
            @Parameter(description = "Whether to match with the current location", example = "false")
                    @RequestParam(defaultValue = "false")
                    Boolean matchWithCurrentLocation,
            @Parameter(description = "Distance in kilometers to search for job offers", example = "5")
                    @RequestParam(defaultValue = "25")
                    int radius,
            @Parameter(description = "Page size", example = "10") @RequestParam(defaultValue = "10") int size,
            @Parameter(description = "Page number (starting from 0)", example = "0") @RequestParam(defaultValue = "0")
                    int page,
            @Parameter(description = "Sort field", example = "id") @RequestParam(defaultValue = "id", required = false)
                    String sort,
            @Parameter(description = "Sort direction (ASC or DESC)", example = "ASC")
                    @RequestParam(defaultValue = "DESC")
                    String sortDirection,
            @Parameter(description = "Type of social support", example = "FACILITY") @RequestParam
                    SocialSupportType type) {
        if (matchWithCurrentLocation && (currentLatitude == null || currentLongitude == null)) {
            throw new IllegalArgumentException(
                    "currentLatitude and currentLongitude are required when matchWithCurrentLocation is true");
        }
        Pageable pageable = PaginationUtils.createPageable(page, size, sort, sortDirection);

        UUID userId = AuthUtils.getCurrentAuthenticatedUserId();
        Page<SocialSupport> resources = this.resourceUseCases.findNearbySocialSupport(
                userId, pageable, currentLatitude, currentLongitude, matchWithCurrentLocation, radius, type);
        Page<SocialSupportResponseDto> resourcesPage = resources.map(resourceMapper::toSocialSupportDto);
        return ResponseEntity.ok(PageMapper.toCustomPage(resourcesPage));
    }

    @GetMapping("/psychological-support/nearby")
    @Operation(
            summary = "Find nearby psychological support resources",
            description = "Find nearby psychological support resources based on the user's current location.")
    public ResponseEntity<CustomPage<PsychologicalSupportResponseDto>> findNearbyPsychologicalSupport(
            @Parameter(description = "Current latitude of the user", example = "37.7749")
                    @RequestParam(required = false)
                    Double currentLatitude,
            @Parameter(description = "Current longitude of the user", example = "-122.4194")
                    @RequestParam(required = false)
                    Double currentLongitude,
            @Parameter(description = "Whether to match with the current location", example = "false")
                    @RequestParam(defaultValue = "false")
                    Boolean matchWithCurrentLocation,
            @Parameter(description = "Distance in kilometers to search for job offers", example = "5")
                    @RequestParam(defaultValue = "25")
                    int radius,
            @Parameter(description = "Page size", example = "10") @RequestParam(defaultValue = "10") int size,
            @Parameter(description = "Page number (starting from 0)", example = "0") @RequestParam(defaultValue = "0")
                    int page,
            @Parameter(description = "Sort field", example = "id") @RequestParam(defaultValue = "id", required = false)
                    String sort,
            @Parameter(description = "Sort direction (ASC or DESC)", example = "ASC")
                    @RequestParam(defaultValue = "DESC")
                    String sortDirection) {
        if (matchWithCurrentLocation && (currentLatitude == null || currentLongitude == null)) {
            throw new IllegalArgumentException(
                    "currentLatitude and currentLongitude are required when matchWithCurrentLocation is true");
        }
        Pageable pageable = PaginationUtils.createPageable(page, size, sort, sortDirection);

        UUID userId = AuthUtils.getCurrentAuthenticatedUserId();
        Page<PsychologicalSupport> resources = this.resourceUseCases.findNearbyPsychologicalSupport(
                userId, pageable, currentLatitude, currentLongitude, matchWithCurrentLocation, radius);
        Page<PsychologicalSupportResponseDto> resourcesPage =
                resources.map(resourceMapper::toPsychologicalSupportResponseDto);
        return ResponseEntity.ok(PageMapper.toCustomPage(resourcesPage));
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
    //  @GetMapping("/grouped/{partnerId}")
    //  @Operation(
    //      summary = "Group resources by type for a specific partner",
    //      description =
    //          "Group resources by type for a specific partner, returning a list of resources for
    // each type.")
    //  public ResponseEntity<Map<String, List<Resource>>> getGroupedByPartnerId(
    //      @PathVariable UUID partnerId) {
    //    return ResponseEntity.ok(resourceUseCases.getAllByPartnerId(partnerId));
    //  }

	@GetMapping("/favorite/financial-support")
	@Operation(
			summary = "Retrieve favorite financial support resources",
			description = "Retrieve a list of favorite financial support resources.")
	public ResponseEntity<List<FinancialSupportResponseDto>> getFavoriteFinancialSupport() {
		return ResponseEntity.ok(resourceUseCases.findFavoriteFinancialSupport().stream()
				.map(resourceMapper::toFinancialSupportResponseDto)
				.toList());
	}

	@GetMapping("/favorite/social-support")
	@Operation(
			summary = "Retrieve favorite social support resources",
			description = "Retrieve a list of favorite social support resources.")
	public ResponseEntity<List<SocialSupportResponseDto>> getFavoriteSocialSupport() {
		return ResponseEntity.ok(resourceUseCases.findFavoriteSocialSupport().stream()
				.map(resourceMapper::toSocialSupportDto)
				.toList());
	}

	@GetMapping("/favorite/psychological-support")
	@Operation(
			summary = "Retrieve favorite psychological support resources",
			description = "Retrieve a list of favorite psychological support resources.")
	public ResponseEntity<List<PsychologicalSupportResponseDto>> getFavoritePsychologicalSupport() {
		return ResponseEntity.ok(resourceUseCases.findFavoritePsychologicalSupport().stream()
				.map(resourceMapper::toPsychologicalSupportResponseDto)
				.toList());
	}

	@PatchMapping("/favorite/financial-support/{id}")
	@Operation(
			summary = "Update favorite status of a financial support resource",
			description = "Update the favorite status of a financial support resource.")
	public ResponseEntity<FinancialSupportResponseDto> updateFavoriteFinancialSupport(
			@PathVariable UUID id,
			@RequestBody Boolean isFavorite) {
		FinancialSupport financialSupport = resourceUseCases.updateIsFavoriteFinancialSupport(id, isFavorite);
		return ResponseEntity.ok(resourceMapper.toFinancialSupportResponseDto(financialSupport));
	}

	@PatchMapping("/favorite/social-support/{id}")
	@Operation(
			summary = "Update favorite status of a social support resource",
			description = "Update the favorite status of a social support resource.")
	public ResponseEntity<SocialSupportResponseDto> updateFavoriteSocialSupport(
			@PathVariable UUID id,
			@RequestBody Boolean isFavorite) {
		SocialSupport socialSupport = resourceUseCases.updateIsFavoriteSocialSupport(id, isFavorite);
		return ResponseEntity.ok(resourceMapper.toSocialSupportDto(socialSupport));
	}
	@PatchMapping("/favorite/psychological-support/{id}")
	@Operation(
			summary = "Update favorite status of a psychological support resource",
			description = "Update the favorite status of a psychological support resource.")
	public ResponseEntity<PsychologicalSupportResponseDto> updateFavoritePsychologicalSupport(
			@PathVariable UUID id,
			@RequestBody Boolean isFavorite) {
		PsychologicalSupport psychologicalSupport = resourceUseCases.updateIsFavoritePsychologicalSupport(id, isFavorite);
		return ResponseEntity.ok(resourceMapper.toPsychologicalSupportResponseDto(psychologicalSupport));
	}

}
