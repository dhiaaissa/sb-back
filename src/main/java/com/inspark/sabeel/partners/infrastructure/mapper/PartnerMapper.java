package com.inspark.sabeel.partners.infrastructure.mapper;

import com.inspark.sabeel.auth.infra.dto.request.PartnerRequestDto;
import com.inspark.sabeel.partners.domain.model.Partner;
import com.inspark.sabeel.partners.domain.model.PartnerProjection;
import com.inspark.sabeel.partners.infrastructure.dto.request.AddPartnerDto;
import com.inspark.sabeel.partners.infrastructure.dto.request.UpdatePartnerDto;
import com.inspark.sabeel.partners.infrastructure.dto.response.PartnerResponseDto;
import com.inspark.sabeel.partners.infrastructure.entity.PartnerEntity;
import com.inspark.sabeel.partners.infrastructure.entity.projection.IPartnerProjection;
import java.util.List;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface PartnerMapper {
    PartnerEntity toEntity(Partner partner);

    Partner toModel(PartnerEntity partnerEntity);

    Partner toModelFromAdd(AddPartnerDto partnerDto);

    Partner toModelFromUpdate(UpdatePartnerDto partnerDto);

    PartnerResponseDto toDto(Partner partner);

    List<PartnerEntity> toEntities(List<Partner> partners);

    List<Partner> toModels(List<PartnerEntity> partnerEntities);

    List<PartnerResponseDto> toDtos(List<Partner> partners);

    List<Partner> toModelsFromAdd(List<AddPartnerDto> partnerDtos);

    PartnerProjection toProjection(IPartnerProjection partnerProjection);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    PartnerEntity partialUpdate(PartnerEntity partner, @MappingTarget PartnerEntity partnerEntity);

    PartnerRequestDto toPartnerRequestDto(Partner partner);
}
