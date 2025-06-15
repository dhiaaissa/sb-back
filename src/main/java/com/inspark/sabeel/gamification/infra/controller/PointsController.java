package com.inspark.sabeel.gamification.infra.controller;

import com.azure.core.annotation.Patch;
import com.inspark.sabeel.gamification.domain.model.Points;
import com.inspark.sabeel.gamification.domain.port.input.PointsUseCase;
import com.inspark.sabeel.gamification.infra.dto.Response.PointsResponseDTO;
import com.inspark.sabeel.gamification.infra.mapper.PointsMapper;
import com.inspark.sabeel.utils.AuthUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/game")
@RequiredArgsConstructor
@Tag(name = "Gamification Controller", description = "Endpoints for managing gamification points")
public class PointsController {

  private final PointsUseCase pointsUseCase;
  private final PointsMapper pointsMapper;

  @GetMapping("/user-points")
  @Operation(summary = "Retrieve gamification points for the current user")
  @ApiResponses(
      value = {
        @ApiResponse(
            responseCode = "200",
            description = "Points retrieved successfully",
            content =
                @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = PointsResponseDTO.class))),
        @ApiResponse(
            responseCode = "400",
            description = "Bad request",
            content = @Content(schema = @Schema(hidden = true))),
        @ApiResponse(
            responseCode = "500",
            description = "Internal server error",
            content = @Content(schema = @Schema(hidden = true)))
      })
  public ResponseEntity<PointsResponseDTO> getUserPoints() {
    UUID userId = AuthUtils.getCurrentAuthenticatedUserId();
    Points points = pointsUseCase.getUserPoints(userId);
    PointsResponseDTO responseDTO = pointsMapper.toPointsResponseDTO(points);
    return ResponseEntity.ok(responseDTO);
  }

  @GetMapping("/all-users-points")
  @Operation(summary = "Retrieve all users with their gamification points")
  @ApiResponses(
      value = {
        @ApiResponse(
            responseCode = "200",
            description = "Users and their points retrieved successfully",
            content =
                @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = PointsResponseDTO.class))),
        @ApiResponse(
            responseCode = "500",
            description = "Internal server error",
            content = @Content(schema = @Schema(hidden = true)))
      })
  public ResponseEntity<List<PointsResponseDTO>> getAllUsersWithPoints() {
    List<Points> pointsList = pointsUseCase.getAllUsersWithPoints();
    List<PointsResponseDTO> responseDTOs =
        pointsList.stream().map(pointsMapper::toPointsResponseDTO).toList();
    return ResponseEntity.ok(responseDTOs);
  }

  @PostMapping("/daily-challenge/check-cube")
  @Operation(summary = "Check a cube and earn points for the daily challenge")
  @ApiResponses(
      value = {
        @ApiResponse(
            responseCode = "200",
            description = "Cube checked successfully, points updated",
            content = @Content(mediaType = "application/json")),
        @ApiResponse(
            responseCode = "400",
            description = "Cube already checked for today",
            content = @Content(schema = @Schema(hidden = true))),
        @ApiResponse(
            responseCode = "500",
            description = "Internal server error",
            content = @Content(schema = @Schema(hidden = true)))
      })
  public ResponseEntity<PointsResponseDTO> checkCube() {
    UUID userId = AuthUtils.getCurrentAuthenticatedUserId();
    Points updatedPoints = pointsUseCase.checkCubeForToday(userId);
    PointsResponseDTO responseDTO = pointsMapper.toPointsResponseDTO(updatedPoints);
    return ResponseEntity.ok(responseDTO);
  }

  @PatchMapping("calculate-resources-score")
	  @Operation(summary = "Calculate resources score and update points")
	  @ApiResponses(
		  value = {
			  @ApiResponse(
				  responseCode = "200",
				  description = "Resources score calculated successfully",
				  content =
				  @Content(
					  mediaType = "application/json",
					  schema = @Schema(implementation = PointsResponseDTO.class))),
			  @ApiResponse(
				  responseCode = "400",
				  description = "Bad request",
				  content = @Content(schema = @Schema(hidden = true))),
			  @ApiResponse(
				  responseCode = "500",
				  description = "Internal server error",
				  content = @Content(schema = @Schema(hidden = true)))
		  })
	  public ResponseEntity<PointsResponseDTO> calculateResourcesScore(
	  @RequestBody int resourcesScore) {
	  UUID userId = AuthUtils.getCurrentAuthenticatedUserId();
	  Points points = pointsUseCase.getUserPoints(userId);
	  Points updatedPoints = pointsUseCase.calculateResourcesScore(points, resourcesScore);
	  PointsResponseDTO responseDTO = pointsMapper.toPointsResponseDTO(updatedPoints);
	  return ResponseEntity.ok(responseDTO);
  }

}
