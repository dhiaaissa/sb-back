package com.inspark.sabeel.partners.infrastructure.controller;

import com.inspark.sabeel.partners.domain.model.JobOffer;
import com.inspark.sabeel.partners.domain.port.input.JobOfferUseCases;
import com.inspark.sabeel.partners.infrastructure.dto.request.AddJobOfferDto;
import com.inspark.sabeel.partners.infrastructure.dto.response.JobOfferDto;
import com.inspark.sabeel.partners.infrastructure.mapper.JobOfferMapper;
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
@RequestMapping("/api/v1/job-offers")
@Tag(name = "Job Offers", description = "API for managing job offers")
@RequiredArgsConstructor
public class JobOfferController {

    private final JobOfferUseCases jobOfferUseCases;
    private final JobOfferMapper jobOfferMapper;

    @GetMapping
    @Operation(summary = "Get all job offers", description = "Retrieves a list of all job offers.")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "200",
                        description = "Successful retrieval",
                        content =
                                @Content(
                                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                                        schema = @Schema(implementation = JobOfferDto.class))),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<List<JobOfferDto>> findAll() {
        List<JobOfferDto> jobOffers = this.jobOfferUseCases.findAll().stream()
                .map(jobOfferMapper::toDto)
                .toList();
        return ResponseEntity.ok(jobOffers);
    }

    @GetMapping("/page")
    @Operation(summary = "Get all job offers paginated", description = "Retrieves job offers with pagination support.")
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
    public ResponseEntity<CustomPage<JobOfferDto>> findAllPaginated(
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

        Page<JobOfferDto> jobOffers = this.jobOfferUseCases
                .findAllPaginated(search, pageable, partnerId)
                .map(jobOfferMapper::toDto);
        return ResponseEntity.ok(PageMapper.toCustomPage(jobOffers));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get job offer by ID", description = "Retrieves a specific job offer by its ID.")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "200",
                        description = "Successful retrieval",
                        content =
                                @Content(
                                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                                        schema = @Schema(implementation = JobOfferDto.class))),
                @ApiResponse(responseCode = "404", description = "Job offer not found", content = @Content),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<JobOfferDto> findById(
            @Parameter(description = "ID of the job offer to be retrieved", required = true) @PathVariable UUID id) {
        return new ResponseEntity<>(jobOfferMapper.toDto(jobOfferUseCases.findById(id)), HttpStatus.OK);
    }

    @PostMapping("/{partnerId}")
    @Operation(summary = "Create job offer", description = "Creates a new job offer.")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "201",
                        description = "Job offer created successfully",
                        content =
                                @Content(
                                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                                        schema = @Schema(implementation = JobOfferDto.class))),
                @ApiResponse(responseCode = "400", description = "Invalid input data", content = @Content),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<JobOfferDto> create(
            @RequestBody AddJobOfferDto addJobOfferDto, @PathVariable UUID partnerId) {
        JobOffer jobOffer = jobOfferMapper.toModelFromJobOfferDto(addJobOfferDto);
        return new ResponseEntity<>(
                jobOfferMapper.toDto(jobOfferUseCases.create(jobOffer, partnerId)), HttpStatus.CREATED);
    }

    @PutMapping
    @Operation(summary = "Update job offer", description = "Updates an existing job offer.")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "200",
                        description = "Job offer updated successfully",
                        content =
                                @Content(
                                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                                        schema = @Schema(implementation = JobOfferDto.class))),
                @ApiResponse(responseCode = "400", description = "Invalid input data", content = @Content),
                @ApiResponse(responseCode = "404", description = "Job offer not found", content = @Content),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<JobOfferDto> update(@RequestBody AddJobOfferDto addJobOfferDto) {
        JobOffer jobOffer = jobOfferMapper.toModelFromJobOfferDto(addJobOfferDto);
        JobOffer savedJobOffer = jobOfferUseCases.update(jobOffer);
        return new ResponseEntity<>(jobOfferMapper.toDto(savedJobOffer), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete job offer", description = "Deletes a job offer by its ID.")
    @ApiResponses(
            value = {
                @ApiResponse(responseCode = "204", description = "Job offer deleted successfully"),
                @ApiResponse(responseCode = "404", description = "Job offer not found", content = @Content),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<Void> deleteById(
            @Parameter(description = "ID of the job offer to be deleted", required = true) @PathVariable UUID id) {
        jobOfferUseCases.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
