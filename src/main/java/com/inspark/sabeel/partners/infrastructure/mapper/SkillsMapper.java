package com.inspark.sabeel.partners.infrastructure.mapper;

import com.inspark.sabeel.partners.domain.model.Skill;
import com.inspark.sabeel.partners.infrastructure.dto.request.AddSkillDto;
import com.inspark.sabeel.partners.infrastructure.dto.request.SkillRequestDto;
import com.inspark.sabeel.partners.infrastructure.dto.response.SkillDto;
import com.inspark.sabeel.partners.infrastructure.entity.SkillEntity;
import java.util.List;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public abstract class SkillsMapper {
    public abstract Skill toModelFromAdd(AddSkillDto addSkillDto);

    public abstract List<Skill> toModelsFromAdd(List<AddSkillDto> addSkillDtoList);

    public abstract Skill toModel(SkillDto skillDto);

    public abstract Skill fromRequestDto(SkillRequestDto skillRequestDto);

    public abstract List<Skill> toModels(List<SkillDto> skillDtoList);

    public abstract Skill toModel(SkillEntity skillEntity);

    public abstract List<Skill> toModelsFromEntities(List<SkillEntity> skillList);

    public abstract SkillEntity toEntity(Skill skill);

    public abstract List<SkillEntity> toEntities(List<Skill> skillList);

    public abstract SkillDto toDto(Skill skill);

    public abstract List<SkillDto> toDtos(List<Skill> skillList);
}
