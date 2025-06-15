package com.inspark.sabeel.partners.infrastructure.mapper;

import com.inspark.sabeel.partners.domain.model.FinancialSupport;
import com.inspark.sabeel.partners.domain.model.PsychologicalSupport;
import com.inspark.sabeel.partners.domain.model.SocialSupport;
import com.inspark.sabeel.partners.infrastructure.dto.request.resources.AddFinancialSupportDto;
import com.inspark.sabeel.partners.infrastructure.dto.request.resources.AddPsychologicalSupportDto;
import com.inspark.sabeel.partners.infrastructure.dto.request.resources.AddSocialSupportDto;
import com.inspark.sabeel.partners.infrastructure.dto.response.resources.FinancialSupportResponseDto;
import com.inspark.sabeel.partners.infrastructure.dto.response.resources.PsychologicalSupportResponseDto;
import com.inspark.sabeel.partners.infrastructure.dto.response.resources.SocialSupportResponseDto;
import com.inspark.sabeel.partners.infrastructure.entity.FinancialSupportEntity;
import com.inspark.sabeel.partners.infrastructure.entity.PsychologicalSupportEntity;
import com.inspark.sabeel.partners.infrastructure.entity.SocialSupportEntity;
import com.inspark.sabeel.shared.CycleAvoidingMappingContext;
import com.inspark.sabeel.shared.DoIgnore;
import java.util.List;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface ResourceMapper {

    // Mapping Social Support
    SocialSupportEntity mapToSocialSupportEntity(
            SocialSupport socialSupport, @Context CycleAvoidingMappingContext cycleAvoidingMappingContext);

    SocialSupport mapToSocialSupport(
            SocialSupportEntity socialSupportEntity, @Context CycleAvoidingMappingContext cycleAvoidingMappingContext);

    @DoIgnore
    default SocialSupport toSocialSupport(SocialSupportEntity socialSupportEntity) {
        return mapToSocialSupport(socialSupportEntity, new CycleAvoidingMappingContext());
    }

    @DoIgnore
    default SocialSupportEntity toSocialSupportEntity(SocialSupport socialSupport) {
        return mapToSocialSupportEntity(socialSupport, new CycleAvoidingMappingContext());
    }

    SocialSupport toSocialSupportFromAdd(AddSocialSupportDto addSocialSupportDto);

    SocialSupportResponseDto toSocialSupportDto(SocialSupport socialSupport);

    default List<SocialSupport> toSocialSupports(List<SocialSupportEntity> socialSupportEntities) {
        if (socialSupportEntities == null) {
            return null;
        }
        CycleAvoidingMappingContext context = new CycleAvoidingMappingContext();
        return socialSupportEntities.stream()
            .map(entity -> mapToSocialSupport(entity, context))
            .toList();
    }

    List<SocialSupportResponseDto> toSocialSupportDtos(List<SocialSupport> socialSupports);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    SocialSupportEntity partialSocialSupportUpdate(
            SocialSupportEntity socialSupportEntity, @MappingTarget SocialSupportEntity socialSupport);

    // Mapping Psychological Support
    PsychologicalSupport mapToPsychologicalSupport(
            PsychologicalSupportEntity psychologicalSupportEntity,
            @Context CycleAvoidingMappingContext cycleAvoidingMappingContext);

    PsychologicalSupportEntity mapToPsychologicalSupportEntity(
            PsychologicalSupport psychologicalSupport,
            @Context CycleAvoidingMappingContext cycleAvoidingMappingContext);

    @DoIgnore
    default PsychologicalSupport toPsychologicalSupport(PsychologicalSupportEntity psychologicalSupportEntity) {
        return mapToPsychologicalSupport(psychologicalSupportEntity, new CycleAvoidingMappingContext());
    }

    @DoIgnore
    default PsychologicalSupportEntity toPsychologicalSupportEntity(PsychologicalSupport psychologicalSupport) {
        return mapToPsychologicalSupportEntity(psychologicalSupport, new CycleAvoidingMappingContext());
    }

    PsychologicalSupport toPsychologicalSupportFromAdd(AddPsychologicalSupportDto addPsychologicalSupportDto);

    PsychologicalSupportResponseDto toPsychologicalSupportResponseDto(PsychologicalSupport psychologicalSupport);

    default List<PsychologicalSupport> toPsychologicalSupports(List<PsychologicalSupportEntity> psychologicalSupportEntities) {
        if (psychologicalSupportEntities == null) {
            return null;
        }
        CycleAvoidingMappingContext context = new CycleAvoidingMappingContext();
        return psychologicalSupportEntities.stream()
            .map(entity -> mapToPsychologicalSupport(entity, context))
            .toList();
    }

    List<PsychologicalSupportResponseDto> toPsychologicalSupportDtos(List<PsychologicalSupport> psychologicalSupport);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    PsychologicalSupportEntity partialPsychologicalSupportUpdate(
            PsychologicalSupportEntity psychologicalSupportEntity,
            @MappingTarget PsychologicalSupportEntity psychologicalSupport);

    // Mapping Financial Support
    FinancialSupport mapToFinancialSupport(
            FinancialSupportEntity financialSupportEntity,
            @Context CycleAvoidingMappingContext cycleAvoidingMappingContext);

    FinancialSupportEntity mapToFinancialSupportEntity(
            FinancialSupport financialSupport, @Context CycleAvoidingMappingContext cycleAvoidingMappingContext);

    @DoIgnore
    default FinancialSupport toFinancialSupport(FinancialSupportEntity financialSupportEntity) {
        return mapToFinancialSupport(financialSupportEntity, new CycleAvoidingMappingContext());
    }

    @DoIgnore
    default FinancialSupportEntity toFinancialSupportEntity(FinancialSupport financialSupport) {
        return mapToFinancialSupportEntity(financialSupport, new CycleAvoidingMappingContext());
    }

    FinancialSupport toFinancialSupportFromAdd(AddFinancialSupportDto addFinancialSupportDto);

    FinancialSupportResponseDto toFinancialSupportResponseDto(FinancialSupport financialSupport);

    default List<FinancialSupport> toFinancialSupports(List<FinancialSupportEntity> financialSupportEntities) {
        if (financialSupportEntities == null) {
            return null;
        }
        CycleAvoidingMappingContext context = new CycleAvoidingMappingContext();
        return financialSupportEntities.stream()
            .map(entity -> mapToFinancialSupport(entity, context))
            .toList();
    }

    List<FinancialSupportResponseDto> toFinancialSupportDtos(List<FinancialSupport> financialSupports);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    FinancialSupportEntity partialFinancialSupportUpdate(
            FinancialSupportEntity financialSupportEntity, @MappingTarget FinancialSupportEntity financialSupport);
}
