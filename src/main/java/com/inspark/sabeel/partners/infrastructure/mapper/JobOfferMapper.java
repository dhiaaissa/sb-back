package com.inspark.sabeel.partners.infrastructure.mapper;

import com.inspark.sabeel.partners.domain.model.JobOffer;
import com.inspark.sabeel.partners.infrastructure.dto.request.AddJobOfferDto;
import com.inspark.sabeel.partners.infrastructure.dto.response.JobOfferDto;
import com.inspark.sabeel.partners.infrastructure.entity.JobOfferEntity;
import org.mapstruct.*;

@Mapper(
    unmappedTargetPolicy = ReportingPolicy.IGNORE,
    componentModel = MappingConstants.ComponentModel.SPRING)
public interface JobOfferMapper {
  JobOfferEntity toEntity(JobOffer jobOffer);

  JobOffer toModel(JobOfferEntity jobOfferEntity);

  JobOffer toModelFromJobOfferDto(AddJobOfferDto jobOfferDto);

  JobOfferDto toDto(JobOffer jobOffer);

  @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
  JobOfferEntity partialUpdate(JobOffer jobOffer, @MappingTarget JobOfferEntity jobOfferEntity);
}
