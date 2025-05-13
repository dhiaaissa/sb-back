package com.inspark.sabeel.purchase.infra.controller;


import com.inspark.sabeel.partners.domain.enums.ResourceType;
import com.inspark.sabeel.partners.domain.model.FinancialSupport;
import com.inspark.sabeel.partners.domain.model.PsychologicalSupport;
import com.inspark.sabeel.partners.domain.model.SocialSupport;
import com.inspark.sabeel.partners.infrastructure.mapper.ResourceMapper;
import com.inspark.sabeel.purchase.domain.port.input.PurchaseUseCases;
import com.inspark.sabeel.users.domain.model.User;
import com.inspark.sabeel.users.domain.port.input.UserUseCases;
import com.inspark.sabeel.users.infrastructure.dto.response.UserDto;
import com.inspark.sabeel.users.infrastructure.dto.response.UserSupportDto;
import com.inspark.sabeel.purchase.infra.dto.response.UserPurchaseDto;
import com.inspark.sabeel.users.infrastructure.mapper.UserMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

import static com.inspark.sabeel.utils.AuthUtils.getCurrentAuthenticatedUserId;

@RestController
@RequestMapping("/api/v1/purchase")
@Tag(
	name = "Purchase Ressource",
	description =
		"This API allows users to purchase resources from the platform. ")

@RequiredArgsConstructor
public class PurchaseRessourceController {
	private final PurchaseUseCases purchaseUseCases;
	private final UserMapper userMapper;
	private final ResourceMapper resourceMapper;
	private final UserUseCases userUseCases;


	@PostMapping("add")
	@Operation(
		summary = "Add resources",
		description = "Add a support (financial, social, psychological) to the current authenticated user.")
	@ApiResponses(
		value = {
			@ApiResponse(
				responseCode = "200",
				description = "Ressource added successfully",
				content =
				@Content(
					mediaType = MediaType.APPLICATION_JSON_VALUE,
					schema = @Schema(implementation = UserDto.class))),
			@ApiResponse(responseCode = "400", description = "Invalid input data", content = @Content),
			@ApiResponse(responseCode = "401", description = "Unauthorized", content = @Content),
			@ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
		})
	public ResponseEntity<Void> addSupport(
	    @RequestParam ResourceType type, @RequestParam UUID supportId) {
	    UUID userId = getCurrentAuthenticatedUserId();
		User user = userUseCases.findById(userId);
	    purchaseUseCases.addFinancialSupport(userId, supportId, type);
	    return ResponseEntity.status(HttpStatus.CREATED).build();
	}
	@GetMapping
	@Operation(
		summary = "Get supports by user",
		description = "Get all supports (financial, social, psychological) for the current authenticated user.")
	@ApiResponses(
		value = {
			@ApiResponse(
				responseCode = "200",
				description = "Supports retrieved successfully",
				content =
				@Content(
					mediaType = MediaType.APPLICATION_JSON_VALUE,
					schema = @Schema(implementation = UserSupportDto.class))),
			@ApiResponse(responseCode = "400", description = "Invalid input data", content = @Content),
			@ApiResponse(responseCode = "401", description = "Unauthorized", content = @Content),
			@ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
		})
public ResponseEntity<UserSupportDto> getSupportsByUser() {
    UUID userId = getCurrentAuthenticatedUserId();
    User user = purchaseUseCases.getAllSupportsByUser(userId);
    UserSupportDto userSupportDto = userMapper.toUserSupportDto(user);
    return ResponseEntity.ok(userSupportDto);
}

	@GetMapping("/by-type")
	@Operation(
		summary = "Get supports by user and type",
		description = "Get supports of a specific type (financial, social, psychological) for the current authenticated user.")
	@ApiResponses(
		value = {
			@ApiResponse(
				responseCode = "200",
				description = "Supports retrieved successfully",
				content =
				@Content(
					mediaType = MediaType.APPLICATION_JSON_VALUE,
					schema = @Schema(implementation = UserPurchaseDto.class))),
			@ApiResponse(responseCode = "400", description = "Invalid input data", content = @Content),
			@ApiResponse(responseCode = "401", description = "Unauthorized", content = @Content),
			@ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
		})
	public ResponseEntity<List<?>> getSupportsByUserAndType(@RequestParam ResourceType type) {
		UUID userId = getCurrentAuthenticatedUserId();
		List<?> supports = purchaseUseCases.getSupportsByUser(userId, type);
		List<?> dtoList = switch (type) {
			case FINANCIAL_SUPPORT -> supports.stream()
				.map(s -> resourceMapper.toFinancialSupportResponseDto((FinancialSupport) s))
				.toList();
			case SOCIAL_SUPPORT -> supports.stream()
				.map(s -> resourceMapper.toSocialSupportDto((SocialSupport) s))
				.toList();
			case PSYCHOLOGICAL_SUPPORT -> supports.stream()
				.map(s -> resourceMapper.toPsychologicalSupportResponseDto((PsychologicalSupport) s))
				.toList();
		};
		return ResponseEntity.ok(dtoList);
	}

	@GetMapping("/check")
	@Operation(
		summary = "Check if a support is purchased",
		description = "Verify in the support is purchased by the current authenticated user.")
	@ApiResponses(
		value = {
			@ApiResponse(
				responseCode = "200",
				description = "Support is purchased by the user",
				content =
				@Content(
					mediaType = MediaType.APPLICATION_JSON_VALUE,
					schema = @Schema(implementation = Boolean.class))),
			@ApiResponse(responseCode = "400", description = "Invalid input data", content = @Content),
			@ApiResponse(responseCode = "401", description = "Unauthorized", content = @Content),
			@ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
		})
	public ResponseEntity<Boolean> checkSupportPurchasedByUser(
		@RequestParam UUID supportId,
		@RequestParam ResourceType type) {
		UUID userId = getCurrentAuthenticatedUserId();
		Boolean financialSupportPurchased = purchaseUseCases.isExistingFinancialSupportInUser(userId, supportId, type);
		return ResponseEntity.ok(financialSupportPurchased);
	}
}
