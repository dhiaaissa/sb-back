package com.inspark.sabeel.partners.infrastructure.mapper;

import com.inspark.sabeel.partners.domain.model.JobOffer;
import com.inspark.sabeel.partners.domain.model.Opportunity;
import com.inspark.sabeel.partners.domain.model.Training;
import com.inspark.sabeel.partners.infrastructure.dto.request.AddJobOfferDto;
import com.inspark.sabeel.partners.infrastructure.dto.request.AddTrainingDto;
import com.inspark.sabeel.partners.infrastructure.dto.response.JobOfferDto;
import com.inspark.sabeel.partners.infrastructure.dto.response.TrainingDto;
import com.inspark.sabeel.partners.infrastructure.entity.JobOfferEntity;
import com.inspark.sabeel.partners.infrastructure.entity.OpportunityEntity;
import com.inspark.sabeel.partners.infrastructure.entity.TrainingEntity;
import org.mapstruct.*;

@Mapper(
    unmappedTargetPolicy = ReportingPolicy.IGNORE,
    componentModel = MappingConstants.ComponentModel.SPRING)
public interface OpportunityMapper {

  TrainingEntity toTrainingEntity(Training opportunity);

  Training toTrainingEntity(TrainingEntity trainingEntity);

  JobOfferEntity toJobOfferEntity(JobOffer opportunity);

  JobOffer toJobOfferEntity(JobOfferEntity jobOfferEntity);

  default OpportunityEntity toEntity(Opportunity opportunity) {
    if (opportunity instanceof Training) {
      return toTrainingEntity((Training) opportunity);
    } else {
      return toJobOfferEntity((JobOffer) opportunity);
    }
  }

  default Opportunity toModel(OpportunityEntity opportunity) {
    if (opportunity instanceof TrainingEntity) {
      return toTrainingEntity((TrainingEntity) opportunity);
    } else {
      return toJobOfferEntity((JobOfferEntity) opportunity);
    }
  }

  TrainingDto toDto(Opportunity opportunity);
}
