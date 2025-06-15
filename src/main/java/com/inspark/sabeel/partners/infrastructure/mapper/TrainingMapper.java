package com.inspark.sabeel.partners.infrastructure.mapper;

import com.inspark.sabeel.partners.domain.model.Training;
import com.inspark.sabeel.partners.infrastructure.dto.request.AddTrainingDto;
import com.inspark.sabeel.partners.infrastructure.dto.request.ModifyTrainingDto;
import com.inspark.sabeel.partners.infrastructure.dto.response.TrainingDto;
import com.inspark.sabeel.partners.infrastructure.entity.TrainingEntity;
import com.inspark.sabeel.shared.CycleAvoidingMappingContext;
import com.inspark.sabeel.shared.DoIgnore;
import org.mapstruct.*;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface TrainingMapper {

    TrainingEntity mapToTrainingEntity(
            Training training, @Context CycleAvoidingMappingContext cycleAvoidingMappingContext);

    Training mapToTraining(
            TrainingEntity trainingEntity, @Context CycleAvoidingMappingContext cycleAvoidingMappingContext);

    @DoIgnore
    default TrainingEntity toEntity(Training training) {
        return mapToTrainingEntity(training, new CycleAvoidingMappingContext());
    }

    @DoIgnore
    default Training toModel(TrainingEntity trainingEntity) {
        return mapToTraining(trainingEntity, new CycleAvoidingMappingContext());
    }

    Training toModelFromTrainingDto(AddTrainingDto trainingDto);

	Training toModelFromTrainingDto(ModifyTrainingDto trainingDto);

    TrainingDto toDto(Training opportunity);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    TrainingEntity partialUpdate(TrainingEntity training, @MappingTarget TrainingEntity trainingEntity);
}
