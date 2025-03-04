package com.inspark.sabeel.survey.infrastructure.mapper;

import com.inspark.sabeel.shared.CycleAvoidingMappingContext;
import com.inspark.sabeel.shared.DoIgnore;
import com.inspark.sabeel.survey.domain.model.Option;
import com.inspark.sabeel.survey.domain.model.Question;
import com.inspark.sabeel.survey.domain.model.Survey;
import com.inspark.sabeel.survey.infrastructure.dto.request.SurveyRequestDTO;
import com.inspark.sabeel.survey.infrastructure.dto.response.SurveyResponseDTO;
import com.inspark.sabeel.survey.infrastructure.entities.OptionsEntity;
import com.inspark.sabeel.survey.infrastructure.entities.QuestionEntity;
import com.inspark.sabeel.survey.infrastructure.entities.SurveyEntity;
import org.mapstruct.Context;
import org.mapstruct.Mapper;
import org.mapstruct.Named;

import java.util.UUID;

@Mapper(componentModel = "spring")
public abstract class SurveyMapper {

    // Map Question to QuestionEntity
    @Named("mapToQuestionEntity")
    public abstract QuestionEntity mapToQuestionEntity(
            Question question, @Context CycleAvoidingMappingContext cycleAvoidingMappingContext);

    // Map Option to OptionsEntity
    @Named("mapToAnswerOptionEntity")
    public abstract OptionsEntity mapToAnswerOptionEntity(
            Option option, @Context CycleAvoidingMappingContext cycleAvoidingMappingContext);

    // Map Survey to SurveyEntity
    @Named("mapToSurveyEntity")
    public abstract SurveyEntity mapToSurveyEntity(
            Survey survey, @Context CycleAvoidingMappingContext cycleAvoidingMappingContext);

    // Map SurveyEntity to Survey
    @Named("mapToSurvey")
    public abstract Survey mapToSurvey(
            SurveyEntity surveyEntity, @Context CycleAvoidingMappingContext cycleAvoidingMappingContext);

    // Map SurveyRequestDTO to Survey
    @Named("toSurvey")
    public abstract Survey toSurvey(SurveyRequestDTO surveyRequestDTO);

    // Map Survey to SurveyResponseDTO
    @Named("toSurveyResponseDTO")
    public abstract SurveyResponseDTO toSurveyResponseDTO(Survey survey);

    // Map QuestionRequestDTO to Question
    @Named("toQuestionFromRequest")
    public abstract Question toQuestionFromRequest(UUID question);

    // Map OptionRequestDto to Option
    @Named("toOptionFromRequest")
    public abstract Option toOptionFromRequest(UUID optionRequestDto);

    // Convenience methods
    @DoIgnore
    public QuestionEntity toQuestionEntity(Question question) {
        return mapToQuestionEntity(question, new CycleAvoidingMappingContext());
    }

    @DoIgnore
    public OptionsEntity toAnswerOptionEntity(Option option) {
        return mapToAnswerOptionEntity(option, new CycleAvoidingMappingContext());
    }

    @DoIgnore
    public SurveyEntity toSurveyEntity(Survey survey) {
        return mapToSurveyEntity(survey, new CycleAvoidingMappingContext());
    }

    @DoIgnore
    public Survey toSurvey(SurveyEntity surveyEntity) {
        return mapToSurvey(surveyEntity, new CycleAvoidingMappingContext());
    }
}