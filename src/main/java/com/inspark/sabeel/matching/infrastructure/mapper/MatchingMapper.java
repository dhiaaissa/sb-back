package com.inspark.sabeel.matching.infrastructure.mapper;

import com.inspark.sabeel.matching.domain.model.MatchedJobOffer;
import com.inspark.sabeel.matching.domain.model.MatchedTraining;
import com.inspark.sabeel.matching.infrastructure.dto.MatchedJobOfferDto;
import com.inspark.sabeel.matching.infrastructure.dto.MatchedTrainingDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(
    unmappedTargetPolicy = ReportingPolicy.IGNORE,
    componentModel = MappingConstants.ComponentModel.SPRING)
public interface MatchingMapper {

  MatchedJobOfferDto toDto(MatchedJobOffer matchedJobOffer);

  MatchedTrainingDto toDto(MatchedTraining matchedTraining);
}
