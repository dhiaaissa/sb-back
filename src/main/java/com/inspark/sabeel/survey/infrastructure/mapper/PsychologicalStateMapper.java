package com.inspark.sabeel.survey.infrastructure.mapper;

import com.inspark.sabeel.shared.CycleAvoidingMappingContext;
import com.inspark.sabeel.survey.domain.model.PsychologicalState;
import com.inspark.sabeel.survey.infrastructure.dto.response.PsychologicalStateResponseDTO;
import com.inspark.sabeel.survey.infrastructure.dto.response.UserAnswerResponseDto;
import com.inspark.sabeel.survey.infrastructure.entities.PsychologicalStateEntity;
import org.mapstruct.Context;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public abstract class PsychologicalStateMapper {

  public abstract PsychologicalStateResponseDTO toPsychologicalStateResponseDto(
      PsychologicalState state,
      List<UserAnswerResponseDto> userAnswerResponseDtos,
      @Context CycleAvoidingMappingContext cycleAvoidingMappingContext);

  public PsychologicalStateResponseDTO toPsychologicalStateResponseDto(
      PsychologicalState state, List<UserAnswerResponseDto> userAnswerResponseDtos) {
    return toPsychologicalStateResponseDto(
        state, userAnswerResponseDtos, new CycleAvoidingMappingContext());
  }

  public abstract PsychologicalStateEntity toEntity(
      PsychologicalState state, @Context CycleAvoidingMappingContext cycleAvoidingMappingContext);

  public PsychologicalStateEntity toEntity(PsychologicalState state) {
    return toEntity(state, new CycleAvoidingMappingContext());
  }
}
