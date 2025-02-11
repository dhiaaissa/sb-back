package com.inspark.sabeel.codeGenerator.Infrastructure.Mapper;

import com.inspark.sabeel.codeGenerator.Domain.Model.PINCode;
import com.inspark.sabeel.codeGenerator.Infrastructure.DTO.Response.PINCodeDTOResponse;
import com.inspark.sabeel.codeGenerator.Infrastructure.Entity.PINCodeEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.Optional;

@Mapper(componentModel = "spring")
public interface PINCodeMapper {

    /**
     * Maps a PINCode domain model to a PINCodeEntity.
     *
     * @param pinCode The PINCode domain model.
     * @return The corresponding PINCodeEntity.
     */
    PINCodeEntity toEntity(PINCode pinCode);

    @Mapping(target = "id", source = "entity.id")
    @Mapping(target = "code", source = "entity.code")
    @Mapping(target = "expirationDate", source = "entity.expirationDate")
    @Mapping(target = "used", source = "entity.used")
    PINCode toModel(PINCodeEntity entity);

    /**
     * Maps a PINCode domain model to a PINCodeDTOResponse DTO.
     *
     * @param pinCode The PINCode domain model.
     * @return The corresponding PINCodeDTOResponse DTO.
     */
    @Mapping(target = "code", source = "pinCode.code")
    @Mapping(target = "expirationDate", source = "pinCode.expirationDate")
    @Mapping(target = "used", source = "pinCode.used")
    PINCodeDTOResponse toDTO(PINCode pinCode);

    /**
     * Converts an Optional<PINCodeEntity> to an Optional<PINCode>.
     *
     * @param optionalEntity The Optional<PINCodeEntity>.
     * @return The corresponding Optional<PINCode>.
     */
    default Optional<PINCode> toModel(Optional<PINCodeEntity> optionalEntity) {
        return optionalEntity.map(this::toModel);
    }
}