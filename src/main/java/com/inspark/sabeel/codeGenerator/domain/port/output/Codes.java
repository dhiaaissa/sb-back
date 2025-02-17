package com.inspark.sabeel.codeGenerator.domain.port.output;

import com.inspark.sabeel.codeGenerator.domain.model.Code;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.awt.image.BufferedImage;
import java.util.Optional;
import java.util.UUID;

public interface Codes {
    Code save(Code code);

    Optional<Code> findById(UUID id);

    Optional<Code> findByCode(String code);


    boolean existsByCode(String code);

    Page<Code> findAll(Pageable pageable);

    BufferedImage generateQRCodeImage(String code);
}