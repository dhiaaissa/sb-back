package com.inspark.sabeel.codeGenerator.Infrastructure.Mapper;

import com.inspark.sabeel.codeGenerator.Domain.Model.PINCode;
import com.inspark.sabeel.codeGenerator.Domain.Model.QRCode;
import com.inspark.sabeel.codeGenerator.Infrastructure.DTO.Response.PINCodeDTOResponse;
import com.inspark.sabeel.codeGenerator.Infrastructure.DTO.Response.QRCodeDTOResponse;
import com.inspark.sabeel.codeGenerator.Infrastructure.Entity.QRCodeEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

import java.util.List;
import java.util.Optional;

@Mapper(componentModel = "spring", uses = PINCodeMapper.class)
public interface QRCodeMapper {

    /**
     * Maps a QRCode domain model to a QRCodeEntity.
     *
     * @param qrCode The QRCode domain model.
     * @return The corresponding QRCodeEntity.
     */
    QRCodeEntity toEntity(QRCode qrCode);

    QRCode toModel(QRCodeEntity entity);

    /**
     * Maps a QRCode domain model to a QRCodeDTOResponse DTO.
     *
     * @param qrCode The QRCode domain model.
     * @return The corresponding QRCodeDTOResponse DTO.
     */
    @Mapping(target = "id", source = "qrCode.id")
    @Mapping(target = "expirationDate", source = "qrCode.expirationDate")
    @Mapping(target = "imageUrl", source = "qrCode.imageUrl") // Map image path
    @Mapping(target = "pinCode", source = "qrCode.pinCode", qualifiedByName = "toPINCodeDTOResponse")
    // Explicitly specify the mapping method
    QRCodeDTOResponse toDTO(QRCode qrCode);

    /**
     * Converts an Optional<QRCodeEntity> to an Optional<QRCode>.
     *
     * @param optionalEntity The Optional<QRCodeEntity>.
     * @return The corresponding Optional<QRCode>.
     */
    default Optional<QRCode> toModel(Optional<QRCodeEntity> optionalEntity) {
        return optionalEntity.map(this::toModel);
    }

    /**
     * Explicitly maps a PINCode to a PINCodeDTOResponse using the named method.
     *
     * @param pinCode The PINCode domain model.
     * @return The corresponding PINCodeDTOResponse DTO.
     */
    @Named("toPINCodeDTOResponse")
    default PINCodeDTOResponse toPINCodeDTOResponse(PINCode pinCode) {
        if (pinCode == null) {
            return null;
        }
        return pinCodeMapper().toDTO(pinCode); // Delegate to PINCodeMapper
    }

    /**
     * Provides access to the PINCodeMapper instance.
     *
     * @return The PINCodeMapper instance.
     */
    default PINCodeMapper pinCodeMapper() {
        return Mappers.getMapper(PINCodeMapper.class); // Use MapStruct's factory to get the PINCodeMapper instance
    }

    List<QRCode> toModels(List<QRCodeEntity> qrCodeEntities);
}