package com.inspark.sabeel.codegenerator.domain.port.output;

import com.inspark.sabeel.codegenerator.domain.model.Code;
import java.awt.image.BufferedImage;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface Codes {
    Code save(Code code);

    Optional<Code> findById(UUID id);

    Optional<Code> findByCode(String code);

    boolean existsByCode(String code);

    Page<Code> findAll(Pageable pageable);

    List<Code> findCodesByUserId(UUID userId);

    Map<String, Object> getQrCodesStats();

    BufferedImage generateQRCodeImage(String code);
}
