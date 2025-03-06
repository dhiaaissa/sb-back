package com.inspark.sabeel.codegenerator.infrastructure.mapper;

import com.inspark.sabeel.codegenerator.domain.model.Code;
import com.inspark.sabeel.codegenerator.infrastructure.dto.response.CodeResponse;
import com.inspark.sabeel.codegenerator.infrastructure.entity.CodeEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CodeMapper {

    CodeResponse toDTO(Code code);

    Code toModel(CodeEntity codeEntity);

    CodeEntity toEntity(Code code);
}
