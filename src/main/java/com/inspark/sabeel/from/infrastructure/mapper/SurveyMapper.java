package com.inspark.sabeel.from.infrastructure.mapper;

import com.inspark.sabeel.from.domain.model.AnswerOption;
import com.inspark.sabeel.from.domain.model.Question;
import com.inspark.sabeel.from.domain.model.Survey;
import com.inspark.sabeel.from.infrastructure.dto.request.AnswerDTO;
import com.inspark.sabeel.from.infrastructure.dto.request.SurveyRequestDTO;
import com.inspark.sabeel.from.infrastructure.dto.response.AnswerOptionResponseDTO;
import com.inspark.sabeel.from.infrastructure.dto.response.QuestionResponseDTO;
import com.inspark.sabeel.from.infrastructure.dto.response.SurveyResponseDTO;
import com.inspark.sabeel.from.infrastructure.entities.AnswerOptionsEntity;
import com.inspark.sabeel.from.infrastructure.entities.QuestionEntity;
import com.inspark.sabeel.from.infrastructure.entities.SurveyEntity;
import com.inspark.sabeel.shared.CycleAvoidingMappingContext;
import com.inspark.sabeel.shared.DoIgnore;
import org.mapstruct.Context;
import org.mapstruct.Mapper;

import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public abstract class SurveyMapper {

    @DoIgnore
    public abstract QuestionEntity mapToQuestionEntity(
            Question question, @Context CycleAvoidingMappingContext cycleAvoidingMappingContext);

    @DoIgnore
    public abstract AnswerOptionsEntity mapToAnswerOptionEntity(
            AnswerOption answerOption, @Context CycleAvoidingMappingContext cycleAvoidingMappingContext);

    @DoIgnore
    public abstract SurveyEntity mapToSurveyEntity(
            Survey survey, @Context CycleAvoidingMappingContext cycleAvoidingMappingContext);

    @DoIgnore
    public abstract Survey mapToSurvey(
            SurveyEntity surveyEntity, @Context CycleAvoidingMappingContext cycleAvoidingMappingContext);

    @DoIgnore
    public QuestionEntity toQuestionEntity(Question question) {
        return mapToQuestionEntity(question, new CycleAvoidingMappingContext());
    }

    @DoIgnore
    public AnswerOptionsEntity toAnswerOptionEntity(AnswerOption answerOption) {
        return mapToAnswerOptionEntity(answerOption, new CycleAvoidingMappingContext());
    }

    @DoIgnore
    public SurveyEntity toSurveyEntity(Survey survey) {
        return mapToSurveyEntity(survey, new CycleAvoidingMappingContext());
    }

    @DoIgnore
    public Survey toSurvey(SurveyEntity surveyEntity) {
        return mapToSurvey(surveyEntity, new CycleAvoidingMappingContext());
    }

    public abstract Survey toSurvey(SurveyRequestDTO surveyRequestDTO);

    public abstract SurveyRequestDTO toSurveyRequestDTO(SurveyEntity surveyEntity);

    public abstract Survey toSurveyDTO(SurveyEntity surveyEntity);


    public SurveyResponseDTO toSurveyResponseDTO(Survey survey) {
        if (survey == null) {
            return null;
        }
        CycleAvoidingMappingContext cycleAvoidingMappingContext = new CycleAvoidingMappingContext();
        return new SurveyResponseDTO(
                survey.getId(),
                survey.getTitle(),
                survey.getDescription(),
                survey.getCategory(),
                survey.getQuestions().stream()
                        .map(question -> toQuestionResponseDTO(question, cycleAvoidingMappingContext))
                        .collect(Collectors.toList())
        );
    }

    public QuestionResponseDTO toQuestionResponseDTO(Question question, @Context CycleAvoidingMappingContext cycleAvoidingMappingContext) {
        if (question == null) {
            return null;
        }
        return new QuestionResponseDTO(
                question.getId(),
                question.getValue(),
                question.getQuestionType(),
                question.getQuestionOrder(),
                question.getAnswerOptions().stream()
                        .map(answerOption -> toAnswerOptionResponseDTO(answerOption, cycleAvoidingMappingContext))
                        .collect(Collectors.toList())
        );
    }

    public AnswerOptionResponseDTO toAnswerOptionResponseDTO(AnswerOption answerOption, @Context CycleAvoidingMappingContext cycleAvoidingMappingContext) {
        if (answerOption == null) {
            return null;
        }
        return new AnswerOptionResponseDTO(
                answerOption.getId(),
                List.of(new AnswerDTO(answerOption.getId(), answerOption.getValue()))
        );
    }
}