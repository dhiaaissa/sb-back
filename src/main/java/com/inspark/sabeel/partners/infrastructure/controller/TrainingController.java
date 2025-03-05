package com.inspark.sabeel.partners.infrastructure.controller;

import com.inspark.sabeel.partners.domain.port.input.TrainingUseCases;
import com.inspark.sabeel.partners.infrastructure.dto.request.AddTrainingDto;
import com.inspark.sabeel.partners.infrastructure.dto.response.TrainingDto;
import com.inspark.sabeel.partners.infrastructure.mapper.TrainingMapper;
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
@RequestMapping("/api/v1/trainings")
@Tag(name = "Trainings", description = "Trainings API")
@RequiredArgsConstructor
public class TrainingController {

    private final TrainingUseCases trainingUseCases;
    private final TrainingMapper trainingMapper;

    @GetMapping
    public ResponseEntity<List<TrainingDto>> findAll() {
        List<TrainingDto> psychologists = this.trainingUseCases.findAll().stream()
                .map(trainingMapper::toDto)
                .toList();
        return ResponseEntity.ok(psychologists);
    }

    @GetMapping("/page")
    public ResponseEntity<CustomPage<TrainingDto>> findAllPaginated(
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "") String search,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "id", required = false) String sort,
            @RequestParam(defaultValue = "ASC") String sortDirection) {

        Pageable pageable = PaginationUtils.createPageable(page, size, sort, sortDirection);

        Page<TrainingDto> psychologists =
                this.trainingUseCases.findAllPaginated(search, pageable).map(trainingMapper::toDto);
        return ResponseEntity.ok(PageMapper.toCustomPage(psychologists));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TrainingDto> findById(@PathVariable UUID id) {
        return new ResponseEntity<>(trainingMapper.toDto(trainingUseCases.findById(id)), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<TrainingDto> create(@RequestBody AddTrainingDto addTrainingDto) {
        return new ResponseEntity<>(
                trainingMapper.toDto(trainingUseCases.create(trainingMapper.toModelFromTrainingDto(addTrainingDto))),
                HttpStatus.CREATED);
    }

    @PutMapping
    public ResponseEntity<TrainingDto> update(@RequestBody AddTrainingDto addTrainingDto) {
        return new ResponseEntity<>(
                trainingMapper.toDto(trainingUseCases.update(trainingMapper.toModelFromTrainingDto(addTrainingDto))),
                HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable UUID id) {
        trainingUseCases.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
