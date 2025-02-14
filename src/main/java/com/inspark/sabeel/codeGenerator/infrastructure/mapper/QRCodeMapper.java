package com.inspark.sabeel.codeGenerator.infrastructure.mapper;

import com.inspark.sabeel.codeGenerator.domain.model.QRCode;
import com.inspark.sabeel.codeGenerator.infrastructure.dto.Response.QRCodeResponse;
import com.inspark.sabeel.codeGenerator.infrastructure.entity.QRCodeEntity;
import java.util.List;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface QRCodeMapper {

  QRCodeEntity toEntity(QRCode qrCode);

  QRCode toModel(QRCodeEntity entity);

  QRCodeResponse toDTO(QRCode qrCode);

  List<QRCode> toModels(List<QRCodeEntity> qrCodeEntities);
}
