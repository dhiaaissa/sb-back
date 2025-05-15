package com.inspark.sabeel.favorite.infrastructure.controller;

import com.inspark.sabeel.favorite.domain.enums.FavoriteType;
import com.inspark.sabeel.favorite.domain.model.Favorite;
import com.inspark.sabeel.favorite.domain.port.input.FavoriteUseCases;
import com.inspark.sabeel.favorite.infrastructure.dto.request.FavoriteRequestDTO;
import com.inspark.sabeel.favorite.infrastructure.dto.response.FavoriteResponseDTO;
import com.inspark.sabeel.favorite.infrastructure.mapper.FavoriteMapper;
import com.inspark.sabeel.utils.AuthUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/favorite")
@RequiredArgsConstructor
public class FavoriteController {

  private final FavoriteUseCases favoriteUseCases;
  private final FavoriteMapper favoriteMapper;

  @GetMapping("/type/{favoriteType}")
  @Operation(
      summary = "Get favorites by type",
      description =
          "Retrieves a list of favorite items for the authenticated user filtered by favorite type.")
  @ApiResponses(
      value = {
        @ApiResponse(
            responseCode = "200",
            description = "List of favorites retrieved successfully",
            content = @Content(schema = @Schema(implementation = Favorite.class))),
        @ApiResponse(responseCode = "401", description = "Unauthorized", content = @Content)
      })
  public ResponseEntity<?> getFavoritesByType(@PathVariable FavoriteType favoriteType) {
    UUID userId = AuthUtils.getCurrentAuthenticatedUserId();
    List<?> items = favoriteUseCases.getAllFavoritesByType(favoriteType, userId);
    return ResponseEntity.ok(items);
  }

  @PostMapping
  @Operation(
      summary = "Add a new favorite",
      description = "Adds a new favorite item for the authenticated user.")
  @ApiResponses(
      value = {
        @ApiResponse(
            responseCode = "200",
            description = "Favorite added successfully",
            content = @Content(schema = @Schema(implementation = Favorite.class))),
        @ApiResponse(responseCode = "400", description = "Invalid input", content = @Content),
        @ApiResponse(responseCode = "401", description = "Unauthorized", content = @Content)
      })
  public ResponseEntity<FavoriteResponseDTO> addFavorite(
      @Parameter(
              description = "Favorite request data",
              required = true,
              schema = @Schema(implementation = FavoriteRequestDTO.class))
          @RequestBody
          FavoriteRequestDTO favoriteRequestDTO) {
    UUID userId = AuthUtils.getCurrentAuthenticatedUserId();
    Favorite favorite = favoriteMapper.toModel(favoriteRequestDTO);
    Favorite savedFavorite = favoriteUseCases.addFavorite(favorite, userId);
    FavoriteResponseDTO responseDto = favoriteMapper.toResponseDto(savedFavorite);
    return ResponseEntity.ok(responseDto);
  }

  @DeleteMapping("/{itemId}")
  @Operation(
      summary = "Delete a favorite by item ID",
      description = "Deletes a favorite item for the authenticated user based on the item ID.")
  @ApiResponses(
      value = {
        @ApiResponse(
            responseCode = "204",
            description = "Favorite deleted successfully",
            content = @Content),
        @ApiResponse(responseCode = "401", description = "Unauthorized", content = @Content),
        @ApiResponse(responseCode = "404", description = "Favorite not found", content = @Content)
      })
  public ResponseEntity<Void> deleteFavorite(
      @Parameter(description = "ID of the item to be removed from favorites", required = true)
          @PathVariable
          UUID itemId) {
    UUID userId = AuthUtils.getCurrentAuthenticatedUserId();
    favoriteUseCases.removeFavorite(itemId, userId);
    return ResponseEntity.noContent().build();
  }

  @GetMapping("/check/{itemId}")
  @Operation(
      summary = "Check if item is favorite",
      description = "Checks if an item is already in the authenticated user's favorites.")
  @ApiResponses(
      value = {
        @ApiResponse(
            responseCode = "200",
            description = "Successfully checked favorite status",
            content = @Content(schema = @Schema(implementation = Boolean.class))),
        @ApiResponse(responseCode = "401", description = "Unauthorized", content = @Content)
      })
  public ResponseEntity<Boolean> isFavorite(
      @Parameter(description = "ID of the item to check", required = true) @PathVariable
          UUID itemId) {
    UUID userId = AuthUtils.getCurrentAuthenticatedUserId();
    boolean isFavorite = favoriteUseCases.isFavorite(itemId, userId);
    return ResponseEntity.ok(isFavorite);
  }
}
