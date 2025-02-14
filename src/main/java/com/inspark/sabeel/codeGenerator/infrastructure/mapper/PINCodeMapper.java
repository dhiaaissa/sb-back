package com.inspark.sabeel.codeGenerator.infrastructure.mapper;

import com.inspark.sabeel.codeGenerator.domain.model.PINCode;
import com.inspark.sabeel.codeGenerator.infrastructure.dto.Response.PINCodeResponse;
import com.inspark.sabeel.codeGenerator.infrastructure.entity.PINCodeEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PINCodeMapper {

  PINCodeEntity toEntity(PINCode pinCode);

  PINCode toModel(PINCodeEntity entity);

  PINCodeResponse toDTO(PINCode pinCode);
}
