package com.inspark.sabeel.survey.infrastructure.mapper;

import com.inspark.sabeel.shared.CycleAvoidingMappingContext;
import com.inspark.sabeel.survey.domain.model.SurveyStatus;
import com.inspark.sabeel.survey.infrastructure.dto.response.SurveyStatusResponseDTO;
import org.mapstruct.Context;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public abstract class SurveyStatusMapper {

    public abstract SurveyStatusResponseDTO toDTO(
            SurveyStatus surveyStatus, @Context CycleAvoidingMappingContext context);

    public abstract SurveyStatus toModel(SurveyStatusResponseDTO dto, @Context CycleAvoidingMappingContext context);

    public SurveyStatusResponseDTO toDTO(SurveyStatus surveyStatus) {
        return this.toDTO(surveyStatus, new CycleAvoidingMappingContext());
    }

    public SurveyStatus toModel(SurveyStatusResponseDTO dto) {
        return this.toModel(dto, new CycleAvoidingMappingContext());
    }
}
