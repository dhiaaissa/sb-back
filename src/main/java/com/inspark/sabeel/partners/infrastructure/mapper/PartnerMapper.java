package com.inspark.sabeel.partners.infrastructure.mapper;

import com.inspark.sabeel.auth.infra.dto.request.PartnerRequestDto;
import com.inspark.sabeel.partners.domain.model.Partner;
import com.inspark.sabeel.partners.domain.model.PartnerProjection;
import com.inspark.sabeel.partners.infrastructure.dto.request.AddPartnerDto;
import com.inspark.sabeel.partners.infrastructure.dto.request.UpdatePartnerDto;
import com.inspark.sabeel.partners.infrastructure.dto.response.PartnerResponseDto;
import com.inspark.sabeel.partners.infrastructure.entity.PartnerEntity;
import com.inspark.sabeel.partners.infrastructure.entity.projection.IPartnerProjection;
import com.inspark.sabeel.shared.CycleAvoidingMappingContext;
import com.inspark.sabeel.shared.DoIgnore;
import java.util.List;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface PartnerMapper {

    PartnerEntity mapToEntity(Partner partner, @Context CycleAvoidingMappingContext cycleAvoidingMappingContext);

    Partner mapToModel(PartnerEntity partnerEntity, @Context CycleAvoidingMappingContext cycleAvoidingMappingContext);

    @DoIgnore
    default PartnerEntity toEntity(Partner partner) {
        return mapToEntity(partner, new CycleAvoidingMappingContext());
    }

    @DoIgnore
    default Partner toModel(PartnerEntity partnerEntity) {
        return mapToModel(partnerEntity, new CycleAvoidingMappingContext());
    }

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
