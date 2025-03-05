package com.inspark.sabeel.partners.infrastructure.controller;

import com.inspark.sabeel.partners.domain.port.input.JobOfferUseCases;
import com.inspark.sabeel.partners.infrastructure.dto.request.AddJobOfferDto;
import com.inspark.sabeel.partners.infrastructure.dto.response.JobOfferDto;
import com.inspark.sabeel.partners.infrastructure.mapper.JobOfferMapper;
import com.inspark.sabeel.shared.pagination.CustomPage;
import com.inspark.sabeel.shared.pagination.PageMapper;
import com.inspark.sabeel.shared.pagination.PaginationUtils;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/job-offers")
@Tag(name = "Job Offers", description = "Job Offers API")
@RequiredArgsConstructor
public class JobOfferController {

    private final JobOfferUseCases jobOfferUseCases;
    private final JobOfferMapper jobOfferMapper;

    @GetMapping
    public ResponseEntity<List<JobOfferDto>> findAll() {
        List<JobOfferDto> jobOffers = this.jobOfferUseCases.findAll().stream()
                .map(jobOfferMapper::toDto)
                .toList();
        return ResponseEntity.ok(jobOffers);
    }

    @GetMapping("/page")
    public ResponseEntity<CustomPage<JobOfferDto>> findAllPaginated(
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "") String search,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "id", required = false) String sort,
            @RequestParam(defaultValue = "ASC") String sortDirection) {

        Pageable pageable = PaginationUtils.createPageable(page, size, sort, sortDirection);

        Page<JobOfferDto> jobOffers =
                this.jobOfferUseCases.findAllPaginated(search, pageable).map(jobOfferMapper::toDto);
        return ResponseEntity.ok(PageMapper.toCustomPage(jobOffers));
    }

    @GetMapping("/{id}")
    public ResponseEntity<JobOfferDto> findById(@PathVariable UUID id) {
        return new ResponseEntity<>(jobOfferMapper.toDto(jobOfferUseCases.findById(id)), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<JobOfferDto> create(@RequestBody AddJobOfferDto addJobOfferDto) {
        return new ResponseEntity<>(
                jobOfferMapper.toDto(jobOfferUseCases.create(jobOfferMapper.toModelFromJobOfferDto(addJobOfferDto))),
                HttpStatus.CREATED);
    }

    @PutMapping
    public ResponseEntity<JobOfferDto> update(@RequestBody AddJobOfferDto addJobOfferDto) {
        return new ResponseEntity<>(
                jobOfferMapper.toDto(jobOfferUseCases.update(jobOfferMapper.toModelFromJobOfferDto(addJobOfferDto))),
                HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable UUID id) {
        jobOfferUseCases.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
