package com.inspark.sabeel.survey.infrastructure.mapper;

import com.inspark.sabeel.shared.CycleAvoidingMappingContext;
import com.inspark.sabeel.shared.DoIgnore;
import com.inspark.sabeel.survey.domain.model.Option;
import com.inspark.sabeel.survey.domain.model.Question;
import com.inspark.sabeel.survey.domain.model.Survey;
import com.inspark.sabeel.survey.infrastructure.dto.request.OptionRequestDto;
import com.inspark.sabeel.survey.infrastructure.dto.request.QuestionRequestDTO;
import com.inspark.sabeel.survey.infrastructure.dto.request.SurveyRequestDTO;
import com.inspark.sabeel.survey.infrastructure.dto.response.SurveyResponseDTO;
import com.inspark.sabeel.survey.infrastructure.entities.OptionsEntity;
import com.inspark.sabeel.survey.infrastructure.entities.QuestionEntity;
import com.inspark.sabeel.survey.infrastructure.entities.SurveyEntity;
import org.mapstruct.Context;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public abstract class SurveyMapper {

    public abstract QuestionEntity mapToQuestionEntity(
            Question question, @Context CycleAvoidingMappingContext cycleAvoidingMappingContext);

    public abstract OptionsEntity mapToAnswerOptionEntity(
            Option option, @Context CycleAvoidingMappingContext cycleAvoidingMappingContext);

    public abstract SurveyEntity mapToSurveyEntity(
            Survey survey, @Context CycleAvoidingMappingContext cycleAvoidingMappingContext);

    public abstract Survey mapToSurvey(
            SurveyEntity surveyEntity, @Context CycleAvoidingMappingContext cycleAvoidingMappingContext);

    public abstract Survey toSurvey(SurveyRequestDTO surveyRequestDTO);

    public abstract SurveyResponseDTO toSurveyResponseDTO(Survey survey);

    public abstract Question toQuestionFromRequest(QuestionRequestDTO question);

    public abstract Option toOptionrFromRequest(OptionRequestDto optionRequestDto);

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
