package com.inspark.sabeel.psychologist.infrastructure.mapper;

import com.inspark.sabeel.psychologist.domain.model.Psychologist;
import com.inspark.sabeel.psychologist.infrastructure.dto.request.PsychologistRequestDto;
import com.inspark.sabeel.psychologist.infrastructure.dto.request.PsychologistUpdateRequest;
import com.inspark.sabeel.psychologist.infrastructure.dto.response.PsychologistDto;
import com.inspark.sabeel.psychologist.infrastructure.entity.PsychologistEntity;
import org.mapstruct.*;

@Mapper(
    unmappedTargetPolicy = ReportingPolicy.IGNORE,
    componentModel = MappingConstants.ComponentModel.SPRING)
public interface PsychologistMapper {
  PsychologistEntity toEntity(Psychologist psychologist);

  Psychologist toModel(PsychologistEntity psychologistEntity);

  PsychologistDto toDto(Psychologist psychologist);

  Psychologist toModelFromRequest(PsychologistRequestDto psychologistRequestDto);

  Psychologist toModelFromUpdateRequest(PsychologistUpdateRequest psychologistRequestDto);

  @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
  PsychologistEntity partialUpdate(
      Psychologist psychologist, @MappingTarget PsychologistEntity psychologistEntity);
}
