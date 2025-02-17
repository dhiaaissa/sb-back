package com.inspark.sabeel.codeGenerator.infrastructure.mapper;

import com.inspark.sabeel.codeGenerator.domain.model.Code;
import com.inspark.sabeel.codeGenerator.infrastructure.dto.response.CodeResponse;
import com.inspark.sabeel.codeGenerator.infrastructure.entity.CodeEntity;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CodeMapper {

    CodeResponse toDTO(Code code);

    Code toModel(CodeEntity codeEntity);

    List<Code> toModels(List<CodeEntity> codeEntities);

    CodeEntity toEntity(Code code);
}