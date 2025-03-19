package com.inspark.sabeel.matching.infrastructure.mapper;

import com.inspark.sabeel.matching.domain.model.MatchedJobOffer;
import com.inspark.sabeel.matching.domain.model.MatchedTraining;
import com.inspark.sabeel.matching.infrastructure.dto.MatchedJobOfferDto;
import com.inspark.sabeel.matching.infrastructure.dto.MatchedTrainingDto;
import com.inspark.sabeel.matching.infrastructure.entity.MatchedJobOfferEntity;
import com.inspark.sabeel.shared.CycleAvoidingMappingContext;
import com.inspark.sabeel.shared.DoIgnore;
import org.mapstruct.Context;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface MatchingMapper {

    MatchedJobOfferEntity mapToJobOfferEntity(
            MatchedJobOffer matchedJobOffer, @Context CycleAvoidingMappingContext cycleAvoidingMappingContext);

    MatchedJobOffer mapToJobOffer(
            MatchedJobOfferEntity matchedJobOfferEntity,
            @Context CycleAvoidingMappingContext cycleAvoidingMappingContext);

    MatchedJobOfferDto toDto(MatchedJobOffer matchedJobOffer);

    MatchedTrainingDto toDto(MatchedTraining matchedTraining);

    @DoIgnore
    default MatchedJobOfferEntity toEntity(MatchedJobOffer matchedJobOffer) {
        return mapToJobOfferEntity(matchedJobOffer, new CycleAvoidingMappingContext());
    }

    @DoIgnore
    default MatchedJobOffer toModel(MatchedJobOfferEntity matchedJobOfferEntity) {
        return mapToJobOffer(matchedJobOfferEntity, new CycleAvoidingMappingContext());
    }
}
