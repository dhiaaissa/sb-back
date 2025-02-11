package com.inspark.sabeel.codeGenerator.Domain.Port.OutPut;

import com.inspark.sabeel.codeGenerator.Domain.Model.PINCode;
import com.inspark.sabeel.codeGenerator.Domain.Model.QRCode;


import java.util.Optional;

public interface QRCodeRepository {

    QRCode save(QRCode qrCode);
    Optional<QRCode> findById(Long id);
}