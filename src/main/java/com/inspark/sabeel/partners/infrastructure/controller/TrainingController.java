package com.inspark.sabeel.partners.infrastructure.controller;

import com.inspark.sabeel.partners.domain.model.Training;
import com.inspark.sabeel.partners.domain.port.input.TrainingUseCases;
import com.inspark.sabeel.partners.infrastructure.dto.request.AddTrainingDto;
import com.inspark.sabeel.partners.infrastructure.dto.request.ModifyTrainingDto;
import com.inspark.sabeel.partners.infrastructure.dto.response.JobOfferDto;
import com.inspark.sabeel.partners.infrastructure.dto.response.TrainingDto;
import com.inspark.sabeel.partners.infrastructure.mapper.TrainingMapper;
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
@RequestMapping("/api/v1/trainings")
@Tag(name = "Trainings", description = "API for managing trainings")
@RequiredArgsConstructor
public class TrainingController {

    private final TrainingUseCases trainingUseCases;
    private final TrainingMapper trainingMapper;

    @GetMapping
    @Operation(summary = "Get all trainings", description = "Retrieves a list of all trainings.")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "200",
                        description = "Successful retrieval",
                        content =
                                @Content(
                                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                                        schema = @Schema(implementation = TrainingDto.class))),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<List<TrainingDto>> findAll() {
        List<TrainingDto> trainings = this.trainingUseCases.findAll().stream()
                .map(trainingMapper::toDto)
                .toList();
        return ResponseEntity.ok(trainings);
    }

    @GetMapping("/page")
    @Operation(summary = "Get all trainings paginated", description = "Retrieves trainings with pagination support.")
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
    public ResponseEntity<CustomPage<TrainingDto>> findAllPaginated(
            @Parameter(description = "Page size", example = "10") @RequestParam(defaultValue = "10") int size,
            @Parameter(description = "Search term") @RequestParam(defaultValue = "") String search,
            @Parameter(description = "Page number (starting from 0)", example = "0") @RequestParam(defaultValue = "0")
                    int page,
            @Parameter(description = "Sort field", example = "id") @RequestParam(defaultValue = "id", required = false)
                    String sort,
            @Parameter(description = "Sort direction (ASC or DESC)", example = "ASC")
                    @RequestParam(defaultValue = "ASC")
                    String sortDirection,
            @Parameter(description = "Partner ID to filter job offers by") @RequestParam(required = false)
                    UUID partnerId) {

        Pageable pageable = PaginationUtils.createPageable(page, size, sort, sortDirection);

        Page<TrainingDto> trainings = this.trainingUseCases
                .findAllPaginated(search, pageable, partnerId)
                .map(trainingMapper::toDto);
        return ResponseEntity.ok(PageMapper.toCustomPage(trainings));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get training by ID", description = "Retrieves a specific training by its ID.")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "200",
                        description = "Successful retrieval",
                        content =
                                @Content(
                                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                                        schema = @Schema(implementation = TrainingDto.class))),
                @ApiResponse(responseCode = "404", description = "Training not found", content = @Content),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<TrainingDto> findById(
            @Parameter(description = "ID of the training to be retrieved", required = true) @PathVariable UUID id) {
        return new ResponseEntity<>(trainingMapper.toDto(trainingUseCases.findById(id)), HttpStatus.OK);
    }

    @PostMapping("/{partnerId}")
    @Operation(summary = "Create training", description = "Creates a new training.")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "201",
                        description = "Training created successfully",
                        content =
                                @Content(
                                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                                        schema = @Schema(implementation = TrainingDto.class))),
                @ApiResponse(responseCode = "400", description = "Invalid input data", content = @Content),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<TrainingDto> create(
            @RequestBody AddTrainingDto addTrainingDto, @PathVariable UUID partnerId) {
        return new ResponseEntity<>(
                trainingMapper.toDto(
                        trainingUseCases.create(trainingMapper.toModelFromTrainingDto(addTrainingDto), partnerId)),
                HttpStatus.CREATED);
    }

    @PutMapping
    @Operation(summary = "Update training", description = "Updates an existing training.")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "200",
                        description = "Training updated successfully",
                        content =
                                @Content(
                                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                                        schema = @Schema(implementation = TrainingDto.class))),
                @ApiResponse(responseCode = "400", description = "Invalid input data", content = @Content),
                @ApiResponse(responseCode = "404", description = "Training not found", content = @Content),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<TrainingDto> update(@RequestBody ModifyTrainingDto modifyTrainingDto) {
		Training training = trainingMapper.toModelFromTrainingDto(modifyTrainingDto);
		Training savedTraining = trainingUseCases.update(training);
        return new ResponseEntity<>(trainingMapper.toDto(savedTraining), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete training", description = "Deletes a training by its ID.")
    @ApiResponses(
            value = {
                @ApiResponse(responseCode = "204", description = "Training deleted successfully"),
                @ApiResponse(responseCode = "404", description = "Training not found", content = @Content),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<Void> deleteById(
            @Parameter(description = "ID of the training to be deleted", required = true) @PathVariable UUID id) {
        trainingUseCases.deleteById(id);
        return ResponseEntity.noContent().build();
    }

	@GetMapping("/favorites")
	public ResponseEntity<List<TrainingDto>> getFavoriteTrainings() {
		List<TrainingDto> favoriteTainings = trainingUseCases.findFavoriteTrainings().stream()
			.map(trainingMapper::toDto)
			.toList();
		return ResponseEntity.ok(favoriteTainings);
	}
}
