package com.inspark.sabeel.psychologist.infrastructure.controller;

import com.inspark.sabeel.psychologist.domain.port.input.PsychologistUseCases;
import com.inspark.sabeel.psychologist.infrastructure.dto.request.PsychologistRequestDto;
import com.inspark.sabeel.psychologist.infrastructure.dto.request.PsychologistUpdateRequest;
import com.inspark.sabeel.psychologist.infrastructure.dto.response.PsychologistDto;
import com.inspark.sabeel.psychologist.infrastructure.mapper.PsychologistMapper;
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
@RequestMapping("/api/v1/psychologists")
@Tag(name = "Psychologists", description = "Psychologists API")
@RequiredArgsConstructor
public class PsychologistController {

    private final PsychologistUseCases psychologistUseCases;
    private final PsychologistMapper psychologistMapper;

    @GetMapping
    public ResponseEntity<List<PsychologistDto>> findAll() {
        List<PsychologistDto> psychologists = this.psychologistUseCases.findAll().stream()
                .map(psychologistMapper::toDto)
                .toList();
        return ResponseEntity.ok(psychologists);
    }

    @GetMapping("/page")
    public ResponseEntity<CustomPage<PsychologistDto>> findAllPaginated(
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "") String search,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "id", required = false) String sort,
            @RequestParam(defaultValue = "ASC") String sortDirection) {

        Pageable pageable = PaginationUtils.createPageable(page, size, sort, sortDirection);

        Page<PsychologistDto> psychologists =
                this.psychologistUseCases.findAll(pageable, search).map(psychologistMapper::toDto);
        return ResponseEntity.ok(PageMapper.toCustomPage(psychologists));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PsychologistDto> findById(@PathVariable UUID id) {
        return new ResponseEntity<>(psychologistMapper.toDto(psychologistUseCases.findById(id)), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<PsychologistDto> create(@RequestBody PsychologistRequestDto psychologistDto) {
        return new ResponseEntity<>(
                psychologistMapper.toDto(
                        psychologistUseCases.create(psychologistMapper.toModelFromRequest(psychologistDto))),
                HttpStatus.CREATED);
    }

    @PostMapping("/batch")
    public ResponseEntity<List<PsychologistDto>> batchCreate(
            @RequestBody List<PsychologistRequestDto> psychologistDtos) {
        List<PsychologistDto> psychologists = this.psychologistUseCases
                .batchCreate(psychologistDtos.stream()
                        .map(psychologistMapper::toModelFromRequest)
                        .toList())
                .stream()
                .map(psychologistMapper::toDto)
                .toList();
        return ResponseEntity.ok(psychologists);
    }

    @PutMapping
    public ResponseEntity<PsychologistDto> update(@RequestBody PsychologistUpdateRequest psychologistDto) {
        return new ResponseEntity<>(
                psychologistMapper.toDto(
                        psychologistUseCases.update(psychologistMapper.toModelFromUpdateRequest(psychologistDto))),
                HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable UUID id) {
        psychologistUseCases.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
