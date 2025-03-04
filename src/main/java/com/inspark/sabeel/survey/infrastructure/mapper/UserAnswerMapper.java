package com.inspark.sabeel.survey.infrastructure.mapper;

import com.inspark.sabeel.shared.CycleAvoidingMappingContext;
import com.inspark.sabeel.shared.DoIgnore;
import com.inspark.sabeel.survey.domain.model.Option;
import com.inspark.sabeel.survey.domain.model.Question;
import com.inspark.sabeel.survey.domain.model.UserAnswer;
import com.inspark.sabeel.survey.infrastructure.dto.request.UserAnswerRequestDto;
import com.inspark.sabeel.survey.infrastructure.dto.response.UserAnswerResponseDto;
import com.inspark.sabeel.survey.infrastructure.entities.OptionsEntity;
import com.inspark.sabeel.survey.infrastructure.entities.QuestionEntity;
import com.inspark.sabeel.survey.infrastructure.entities.UserAnswerEntity;
import org.mapstruct.Context;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public abstract class UserAnswerMapper {

    public static final UserAnswerMapper INSTANCE = Mappers.getMapper(UserAnswerMapper.class);

    @Named("mapToUserAnswerEntity")
    @Mapping(target = "options", ignore = true)
    public abstract UserAnswerEntity mapToUserAnswerEntity(
            UserAnswer userAnswer, @Context CycleAvoidingMappingContext context);

    @Named("mapToUserAnswer")
    public abstract UserAnswer mapToUserAnswer(
            UserAnswerEntity userAnswerEntity, @Context CycleAvoidingMappingContext context);

    @Named("toUserAnswer")
    @Mapping(target = "questions", ignore = true)
    @Mapping(target = "options", ignore = true)
    public abstract UserAnswer toUserAnswer(UserAnswerRequestDto userAnswerRequestDto);

    @Named("toUserAnswerResponseDto")
    public abstract UserAnswerResponseDto toUserAnswerResponseDto(UserAnswer userAnswer);

    @Named("mapToQuestionEntity")
    public abstract QuestionEntity mapToQuestionEntity(
            Question question, @Context CycleAvoidingMappingContext context);

    @Named("mapToQuestion")
    public abstract Question mapToQuestion(
            QuestionEntity questionEntity, @Context CycleAvoidingMappingContext context);

    @Named("mapToOptionEntity")
    public abstract OptionsEntity mapToOptionEntity(
            Option option, @Context CycleAvoidingMappingContext context);

    @Named("mapToOption")
    @Mapping(target = "question", ignore = true)
    public abstract Option mapToOption(
            OptionsEntity optionEntity, @Context CycleAvoidingMappingContext context);

    // Custom mapping method to handle survey_id
    @DoIgnore
    public UserAnswerEntity mapToUserAnswerEntityWithSurveyId(
            UserAnswer userAnswer, UUID surveyId, @Context CycleAvoidingMappingContext context) {
        UserAnswerEntity entity = mapToUserAnswerEntity(userAnswer, context);
        entity.setSurveyId(surveyId);
        return entity;
    }

    // Custom mapping method to handle options
    @DoIgnore
    public List<OptionsEntity> mapToOptionEntities(List<Option> options, @Context CycleAvoidingMappingContext context) {
        if (options == null) {
            return null;
        }
        return options.stream()
                .map(option -> mapToOptionEntity(option, context))
                .collect(Collectors.toList());
    }

    // Custom mapping method to handle questions
    @DoIgnore
    public List<QuestionEntity> mapToQuestionEntities(List<Question> questions, @Context CycleAvoidingMappingContext context) {
        if (questions == null) {
            return null;
        }
        return questions.stream()
                .map(question -> mapToQuestionEntity(question, context))
                .collect(Collectors.toList());
    }

    // Custom mapping method to handle options within questions
    @DoIgnore
    public void mapOptionsToQuestionEntities(List<QuestionEntity> questionEntities, List<Option> options, @Context CycleAvoidingMappingContext context) {
        if (questionEntities == null || options == null) {
            return;
        }
        for (int i = 0; i < questionEntities.size(); i++) {
            QuestionEntity questionEntity = questionEntities.get(i);
            Option option = options.get(i);
            if (option != null) {
                questionEntity.setOptions(options.stream()
                        .map(opt -> mapToOptionEntity(opt, context))
                        .collect(Collectors.toList()));
            }
        }
    }
}