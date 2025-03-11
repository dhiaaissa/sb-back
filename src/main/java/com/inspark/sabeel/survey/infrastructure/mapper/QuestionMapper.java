package com.inspark.sabeel.survey.infrastructure.mapper;

import com.inspark.sabeel.shared.CycleAvoidingMappingContext;
import com.inspark.sabeel.survey.domain.model.Question;
import com.inspark.sabeel.survey.infrastructure.entities.QuestionEntity;
import org.mapstruct.Context;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public abstract class QuestionMapper {

    public abstract QuestionEntity toQuestionEntity(
            Question question, @Context CycleAvoidingMappingContext cycleAvoidingMappingContext);

    public abstract Question toQuestion(
            QuestionEntity questionEntity, @Context CycleAvoidingMappingContext cycleAvoidingMappingContext);
}
