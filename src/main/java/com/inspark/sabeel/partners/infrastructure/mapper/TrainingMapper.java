package com.inspark.sabeel.partners.infrastructure.mapper;

import com.inspark.sabeel.partners.domain.model.Training;
import com.inspark.sabeel.partners.infrastructure.dto.request.AddTrainingDto;
import com.inspark.sabeel.partners.infrastructure.dto.response.TrainingDto;
import com.inspark.sabeel.partners.infrastructure.entity.TrainingEntity;
import org.mapstruct.*;

@Mapper(
    unmappedTargetPolicy = ReportingPolicy.IGNORE,
    componentModel = MappingConstants.ComponentModel.SPRING)
public interface TrainingMapper {

  TrainingEntity toEntity(Training training);

  Training toModel(TrainingEntity trainingEntity);

  Training toModelFromTrainingDto(AddTrainingDto trainingDto);

  TrainingDto toDto(Training opportunity);

  @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
  TrainingEntity partialUpdate(Training training, @MappingTarget TrainingEntity trainingEntity);
}
