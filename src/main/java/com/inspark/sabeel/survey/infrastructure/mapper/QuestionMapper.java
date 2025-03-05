package com.inspark.sabeel.survey.infrastructure.mapper;

import com.inspark.sabeel.survey.domain.model.Question;
import com.inspark.sabeel.survey.infrastructure.entities.QuestionEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface QuestionMapper {

    QuestionEntity toQuestionEntity(Question question);

    Question toQuestion(QuestionEntity questionEntity);
}
