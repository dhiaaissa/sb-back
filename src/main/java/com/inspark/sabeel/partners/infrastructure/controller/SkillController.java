package com.inspark.sabeel.partners.infrastructure.controller;

import com.inspark.sabeel.partners.domain.model.Skill;
import com.inspark.sabeel.partners.domain.port.input.SkillUseCase;
import com.inspark.sabeel.partners.infrastructure.dto.request.AddSkillDto;
import com.inspark.sabeel.partners.infrastructure.dto.response.SkillDto;
import com.inspark.sabeel.partners.infrastructure.mapper.SkillsMapper;
import com.inspark.sabeel.shared.pagination.PaginationUtils;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/skills")
@RequiredArgsConstructor
public class SkillController {
    private final SkillUseCase skillUseCase;
    private final SkillsMapper mapper;

    @PostMapping
    public ResponseEntity<SkillDto> addSkill(@RequestBody AddSkillDto skillDto) {
        Skill skill = skillUseCase.create(mapper.toModelFromAdd(skillDto));
        return new ResponseEntity<>(mapper.toDto(skill), HttpStatus.CREATED);
    }

    @PostMapping("/batch")
    public ResponseEntity<List<SkillDto>> create(@RequestBody List<AddSkillDto> skillDtos) {
        List<Skill> skills = skillUseCase.batchCreate(mapper.toModelsFromAdd(skillDtos));
        return new ResponseEntity<>(mapper.toDtos(skills), HttpStatus.CREATED);
    }

    @PutMapping
    public ResponseEntity<SkillDto> update(@RequestBody SkillDto skillDto) {
        Skill skill = skillUseCase.update(mapper.toModel(skillDto));
        return new ResponseEntity<>(mapper.toDto(skill), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SkillDto> findById(@PathVariable UUID id) {
        return new ResponseEntity<>(mapper.toDto(skillUseCase.findById(id)), HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<SkillDto>> findAll() {
        List<Skill> skills = skillUseCase.findAll();
        return new ResponseEntity<>(mapper.toDtos(skills), HttpStatus.OK);
    }

    @GetMapping("/page")
    public Page<Skill> findAllPaginated(
            @RequestParam(defaultValue = "0", required = false) int page,
            @RequestParam(defaultValue = "10", required = false) int size,
            @RequestParam(defaultValue = "id", required = false) String sort,
            @RequestParam(defaultValue = "", required = false) String search,
            @RequestParam(defaultValue = "asc") String sortDirection) {
        Pageable pageable = PaginationUtils.createPageable(page, size, sort, sortDirection);
        return skillUseCase.findAllPaginated(search, pageable);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable UUID id) {
        skillUseCase.deleteById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteSkills() {
        skillUseCase.deleteAll();
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
