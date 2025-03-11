package com.inspark.sabeel.survey.infrastructure.mapper;

import com.inspark.sabeel.shared.CycleAvoidingMappingContext;
import com.inspark.sabeel.survey.domain.model.Option;
import com.inspark.sabeel.survey.domain.model.Question;
import com.inspark.sabeel.survey.domain.model.UserAnswer;
import com.inspark.sabeel.survey.infrastructure.dto.response.AnswerResponseDto;
import com.inspark.sabeel.survey.infrastructure.dto.response.UserResponseDto;
import com.inspark.sabeel.survey.infrastructure.entities.OptionsEntity;
import com.inspark.sabeel.survey.infrastructure.entities.QuestionEntity;
import com.inspark.sabeel.survey.infrastructure.entities.UserAnswerEntity;
import com.inspark.sabeel.users.domain.model.User;
import org.mapstruct.Context;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public abstract class UserAnswerMapper {

    public abstract QuestionEntity mapToQuestionEntity(
            Question question, @Context CycleAvoidingMappingContext cycleAvoidingMappingContext);

    public abstract OptionsEntity mapToAnswerOptionEntity(
            Option option, @Context CycleAvoidingMappingContext cycleAvoidingMappingContext);

    public abstract UserAnswerEntity mapToUserAnswerEntity(
            UserAnswer userAnswer, @Context CycleAvoidingMappingContext cycleAvoidingMappingContext);

    public abstract UserAnswer mapToUserAnswer(
            UserAnswerEntity userAnswerEntity, @Context CycleAvoidingMappingContext cycleAvoidingMappingContext);

    public UserAnswer mapToUserAnswer(UserAnswerEntity userAnswerEntity) {
        return this.mapToUserAnswer(userAnswerEntity, new CycleAvoidingMappingContext());
    }

    public abstract AnswerResponseDto toAnswerResponseDto(UserAnswer userAnswer);

    public abstract UserResponseDto toUserAnswerResponseDto(UserAnswer userAnswer);

    public UserResponseDto toUserResponseDto(User user) {
        return new UserResponseDto(
                user.getId(), user.getEmail(), user.getFullName(), user.getFirstName(), user.getLastName());
    }
}
