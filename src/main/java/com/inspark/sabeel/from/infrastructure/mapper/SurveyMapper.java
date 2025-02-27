package com.inspark.sabeel.from.infrastructure.mapper;

import com.inspark.sabeel.from.domain.model.Answer;
import com.inspark.sabeel.from.domain.model.Question;
import com.inspark.sabeel.from.domain.model.Survey;
import com.inspark.sabeel.from.infrastructure.dto.request.SurveyRequestDTO;
import com.inspark.sabeel.from.infrastructure.dto.response.SurveyResponseDTO;
import com.inspark.sabeel.from.infrastructure.entities.AnswerEntity;
import com.inspark.sabeel.from.infrastructure.entities.QuestionEntity;
import com.inspark.sabeel.from.infrastructure.entities.SurveyEntity;
import com.inspark.sabeel.shared.CycleAvoidingMappingContext;
import com.inspark.sabeel.shared.DoIgnore;
import org.mapstruct.Context;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public abstract class SurveyMapper {

    public abstract QuestionEntity mapToQuestionEntity(
            Question question, @Context CycleAvoidingMappingContext cycleAvoidingMappingContext);

    public abstract Question mapToQuestion(
            QuestionEntity questionEntity, @Context CycleAvoidingMappingContext cycleAvoidingMappingContext);

    @DoIgnore
    public QuestionEntity toQuestionEntity(Question question) {
        return mapToQuestionEntity(question, new CycleAvoidingMappingContext());
    }

    @DoIgnore
    public Question toQuestionModel(QuestionEntity questionEntity) {
        return mapToQuestion(questionEntity, new CycleAvoidingMappingContext());
    }

    public abstract SurveyEntity mapToSurveyEntity(
            Survey survey, @Context CycleAvoidingMappingContext cycleAvoidingMappingContext);

    public abstract Survey mapToSurvey(
            SurveyEntity surveyEntity, @Context CycleAvoidingMappingContext cycleAvoidingMappingContext);

    @DoIgnore
    public SurveyEntity toSurveyEntity(Survey survey) {
        return mapToSurveyEntity(survey, new CycleAvoidingMappingContext());
    }

    @DoIgnore
    public Survey toSurvey(SurveyEntity surveyEntity) {
        return mapToSurvey(surveyEntity, new CycleAvoidingMappingContext());
    }

    public abstract AnswerEntity toAnswerOptionEntity(
            Answer answer, @Context CycleAvoidingMappingContext cycleAvoidingMappingContext);

    public abstract Answer toAnswerOption(
            AnswerEntity answerEntity, @Context CycleAvoidingMappingContext cycleAvoidingMappingContext);

    @DoIgnore
    public AnswerEntity toAnswerOptionEntity(Answer answer) {
        return toAnswerOptionEntity(answer, new CycleAvoidingMappingContext());
    }

    @DoIgnore
    public Answer toAnswerOption(AnswerEntity answerEntity) {
        return toAnswerOption(answerEntity, new CycleAvoidingMappingContext());
    }

    public abstract List<QuestionEntity> toQuestionEntities(
            List<Question> questions);

    public abstract SurveyResponseDTO toSurveyResponseDTO(
            Survey survey);

    public abstract Survey toSurvey(
            SurveyRequestDTO surveyRequestDTO);

}