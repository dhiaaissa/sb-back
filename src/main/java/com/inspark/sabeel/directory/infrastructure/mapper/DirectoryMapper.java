package com.inspark.sabeel.directory.infrastructure.mapper;

import com.inspark.sabeel.directory.domain.model.Directory;
import com.inspark.sabeel.directory.infrastructure.dto.request.DirectoryRequestDto;
import com.inspark.sabeel.directory.infrastructure.dto.request.DirectoryUpdateRequest;
import com.inspark.sabeel.directory.infrastructure.dto.response.DirectoryDto;
import com.inspark.sabeel.directory.infrastructure.entity.DirectoryEntity;
import org.mapstruct.*;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface DirectoryMapper {
    DirectoryEntity toEntity(Directory directory);

    Directory toModel(DirectoryEntity directoryEntity);

    DirectoryDto toDto(Directory directory);

    Directory toModelFromRequest(DirectoryRequestDto directoryRequestDto);

    Directory toModelFromUpdateRequest(DirectoryUpdateRequest psychologistRequestDto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    DirectoryEntity partialUpdate(Directory directory, @MappingTarget DirectoryEntity directoryEntity);
}
