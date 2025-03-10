package com.inspark.sabeel.partners.infrastructure.controller;

import com.inspark.sabeel.partners.domain.model.Skill;
import com.inspark.sabeel.partners.domain.port.input.SkillUseCase;
import com.inspark.sabeel.partners.infrastructure.dto.request.AddSkillDto;
import com.inspark.sabeel.partners.infrastructure.dto.response.SkillDto;
import com.inspark.sabeel.partners.infrastructure.mapper.SkillsMapper;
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
@RequestMapping("/api/v1/skills")
@RequiredArgsConstructor
@Tag(name = "Skills", description = "API for managing skills")
public class SkillController {
    private final SkillUseCase skillUseCase;
    private final SkillsMapper mapper;

    @PostMapping
    @Operation(summary = "Add a new skill", description = "Creates a new skill.")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "201",
                        description = "Skill created successfully",
                        content =
                                @Content(
                                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                                        schema = @Schema(implementation = SkillDto.class))),
                @ApiResponse(responseCode = "400", description = "Invalid input data", content = @Content),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<SkillDto> addSkill(@RequestBody AddSkillDto skillDto) {
        Skill skill = skillUseCase.create(mapper.toModelFromAdd(skillDto));
        return new ResponseEntity<>(mapper.toDto(skill), HttpStatus.CREATED);
    }

    @PostMapping("/batch")
    @Operation(summary = "Create multiple skills", description = "Creates multiple skills in a batch.")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "201",
                        description = "Skills created successfully",
                        content =
                                @Content(
                                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                                        schema = @Schema(implementation = SkillDto.class))),
                @ApiResponse(responseCode = "400", description = "Invalid input data", content = @Content),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<List<SkillDto>> create(@RequestBody List<AddSkillDto> skillDtos) {
        List<Skill> skills = skillUseCase.batchCreate(mapper.toModelsFromAdd(skillDtos));
        return new ResponseEntity<>(mapper.toDtos(skills), HttpStatus.CREATED);
    }

    @PutMapping
    @Operation(summary = "Update an existing skill", description = "Updates an existing skill's details.")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "200",
                        description = "Skill updated successfully",
                        content =
                                @Content(
                                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                                        schema = @Schema(implementation = SkillDto.class))),
                @ApiResponse(responseCode = "400", description = "Invalid input data", content = @Content),
                @ApiResponse(responseCode = "404", description = "Skill not found", content = @Content),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<SkillDto> update(@RequestBody SkillDto skillDto) {
        Skill skill = skillUseCase.update(mapper.toModel(skillDto));
        return new ResponseEntity<>(mapper.toDto(skill), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get skill by ID", description = "Retrieves a specific skill by its ID.")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "200",
                        description = "Successful retrieval",
                        content =
                                @Content(
                                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                                        schema = @Schema(implementation = SkillDto.class))),
                @ApiResponse(responseCode = "404", description = "Skill not found", content = @Content),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<SkillDto> findById(
            @Parameter(description = "ID of the skill to be retrieved", required = true) @PathVariable UUID id) {
        return new ResponseEntity<>(mapper.toDto(skillUseCase.findById(id)), HttpStatus.OK);
    }

    @GetMapping
    @Operation(summary = "Get all skills", description = "Retrieves a list of all skills.")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "200",
                        description = "Successful retrieval",
                        content =
                                @Content(
                                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                                        schema = @Schema(implementation = SkillDto.class))),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<List<SkillDto>> findAll() {
        List<Skill> skills = skillUseCase.findAll();
        return new ResponseEntity<>(mapper.toDtos(skills), HttpStatus.OK);
    }

    @GetMapping("/page")
    @Operation(
            summary = "Get all skills paginated",
            description = "Retrieves skills with pagination, search and sorting.")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "200",
                        description = "Successful retrieval",
                        content =
                                @Content(
                                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                                        schema = @Schema(implementation = Skill.class))), // Assuming you want to return
                // Page<SkillDto> but
                // Page<Skill> is also acceptable based on your code
                @ApiResponse(responseCode = "400", description = "Invalid pagination parameters", content = @Content),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public Page<Skill> findAllPaginated(
            @Parameter(description = "Page number (starting from 0)", example = "0")
                    @RequestParam(defaultValue = "0", required = false)
                    int page,
            @Parameter(description = "Page size", example = "10") @RequestParam(defaultValue = "10", required = false)
                    int size,
            @Parameter(description = "Sort field", example = "id") @RequestParam(defaultValue = "id", required = false)
                    String sort,
            @Parameter(description = "Search term") @RequestParam(defaultValue = "", required = false) String search,
            @Parameter(description = "Sort direction (asc or desc)", example = "asc")
                    @RequestParam(defaultValue = "asc")
                    String sortDirection) {
        Pageable pageable = PaginationUtils.createPageable(page, size, sort, sortDirection);
        return skillUseCase.findAllPaginated(search, pageable);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete skill by ID", description = "Deletes a skill by its ID.")
    @ApiResponses(
            value = {
                @ApiResponse(responseCode = "204", description = "Skill deleted successfully"),
                @ApiResponse(responseCode = "404", description = "Skill not found", content = @Content),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<Void> deleteById(
            @Parameter(description = "ID of the skill to be deleted", required = true) @PathVariable UUID id) {
        skillUseCase.deleteById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @DeleteMapping
    @Operation(summary = "Delete all skills", description = "Deletes all skills.")
    @ApiResponses(
            value = {
                @ApiResponse(responseCode = "204", description = "All skills deleted successfully"),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<Void> deleteSkills() {
        skillUseCase.deleteAll();
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
