package com.inspark.sabeel.partners.infrastructure.mapper;

import com.inspark.sabeel.partners.domain.model.JobOffer;
import com.inspark.sabeel.partners.infrastructure.dto.request.AddJobOfferDto;
import com.inspark.sabeel.partners.infrastructure.dto.request.ModifyJobOfferDto;
import com.inspark.sabeel.partners.infrastructure.dto.response.JobOfferDto;
import com.inspark.sabeel.partners.infrastructure.entity.JobOfferEntity;
import com.inspark.sabeel.shared.CycleAvoidingMappingContext;
import com.inspark.sabeel.shared.DoIgnore;
import net.datafaker.providers.base.Job;
import org.mapstruct.*;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface JobOfferMapper {

    JobOfferEntity mapToJobOfferEntity(
            JobOffer jobOffer, @Context CycleAvoidingMappingContext cycleAvoidingMappingContext);

    JobOffer mapToJobOffer(
            JobOfferEntity jobOfferEntity, @Context CycleAvoidingMappingContext cycleAvoidingMappingContext);

    @DoIgnore
    default JobOfferEntity toEntity(JobOffer jobOffer) {
        return mapToJobOfferEntity(jobOffer, new CycleAvoidingMappingContext());
    }

    @DoIgnore
    default JobOffer toModel(JobOfferEntity jobOfferEntity) {
        return mapToJobOffer(jobOfferEntity, new CycleAvoidingMappingContext());
    }

    JobOffer toModelFromJobOfferDto(AddJobOfferDto jobOfferDto);

	JobOffer toModelFromJobOfferDto(ModifyJobOfferDto jobOfferDto);

    JobOfferDto toDto(JobOffer jobOffer);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    JobOfferEntity partialUpdate(JobOfferEntity jobOffer, @MappingTarget JobOfferEntity jobOfferEntity);
}
