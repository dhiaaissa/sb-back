package com.inspark.sabeel.codeGenerator.Infrastructure.Repository;

import com.inspark.sabeel.codeGenerator.Domain.Model.QRCode;
import com.inspark.sabeel.codeGenerator.Domain.Port.OutPut.QRCodeRepository;
import com.inspark.sabeel.codeGenerator.Infrastructure.Entity.QRCodeEntity;
import com.inspark.sabeel.codeGenerator.Infrastructure.Mapper.PINCodeMapper;
import com.inspark.sabeel.codeGenerator.Infrastructure.Mapper.QRCodeMapper;
import com.inspark.sabeel.codeGenerator.Infrastructure.Repository.SpringDataJpa.SpringDataQRCodeRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@Transactional
@RequiredArgsConstructor
public class QRCodeRepositoryImpl implements QRCodeRepository {

    private final SpringDataQRCodeRepository springDataQRCodeRepository;
    private final QRCodeMapper qrCodeMapper;
    private final PINCodeMapper pinCodeMapper;


    // QRCodeRepositoryImpl.java
    @Override
    public QRCode save(QRCode qrCode) {
        QRCodeEntity qrCodeEntity = qrCodeMapper.toEntity(qrCode);
        QRCodeEntity savedEntity = springDataQRCodeRepository.save(qrCodeEntity);
        return qrCodeMapper.toModel(savedEntity);
    }

    @Override
    public Optional<QRCode> findById(Long id) {
        Optional<QRCodeEntity> optionalEntity = springDataQRCodeRepository.findById(id);
        return optionalEntity.map(qrCodeMapper::toModel);
    }

    @Override
    public List<QRCode> findAll() {
        List<QRCodeEntity> qrCodeEntities = springDataQRCodeRepository.findAll();
        return qrCodeMapper.toModels(qrCodeEntities);
    }


}