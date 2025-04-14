package com.inspark.sabeel.survey.infrastructure.mapper;

import com.inspark.sabeel.shared.CycleAvoidingMappingContext;
import com.inspark.sabeel.survey.domain.model.PsychologicalState;
import com.inspark.sabeel.survey.infrastructure.dto.response.PsychologicalStateResponseDTO;
import com.inspark.sabeel.survey.infrastructure.dto.response.UserResponseDto;
import com.inspark.sabeel.survey.infrastructure.entities.PsychologicalStateEntity;
import java.util.List;
import org.mapstruct.Context;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public abstract class PsychologicalStateMapper {

    public abstract PsychologicalStateResponseDTO toPsychologicalStateResponseDto(
            PsychologicalState state,
            List<UserResponseDto> userResponseDtos,
            @Context CycleAvoidingMappingContext cycleAvoidingMappingContext);

    public PsychologicalStateResponseDTO toPsychologicalStateResponseDto(
            PsychologicalState state, List<UserResponseDto> userResponseDtos) {
        return toPsychologicalStateResponseDto(state, userResponseDtos, new CycleAvoidingMappingContext());
    }

    public abstract PsychologicalStateEntity toEntity(
            PsychologicalState state, @Context CycleAvoidingMappingContext cycleAvoidingMappingContext);

    public PsychologicalStateEntity toEntity(PsychologicalState state) {
        return toEntity(state, new CycleAvoidingMappingContext());
    }
}
