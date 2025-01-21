package com.inspark.sabeel.auth.infrastructure.mapper;

import com.inspark.sabeel.auth.domain.model.AuthCode;
import com.inspark.sabeel.auth.infrastructure.entity.CodeEntity;
import java.util.List;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public abstract class CodeMapper {

  public abstract CodeEntity toCodeEntity(AuthCode authCode);

  public abstract List<CodeEntity> toCodeEntities(List<AuthCode> authCodes);

  public abstract AuthCode toCode(CodeEntity codeEntity);

  public abstract List<AuthCode> toCodes(List<CodeEntity> codeEntities);
}
