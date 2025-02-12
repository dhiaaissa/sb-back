package com.inspark.sabeel.codeGenerator.Infrastructure.Repository;

import com.inspark.sabeel.codeGenerator.Domain.Model.PINCode;
import com.inspark.sabeel.codeGenerator.Domain.Port.OutPut.PINCodeRepository;
import com.inspark.sabeel.codeGenerator.Infrastructure.Entity.PINCodeEntity;
import com.inspark.sabeel.codeGenerator.Infrastructure.Mapper.PINCodeMapper;
import com.inspark.sabeel.codeGenerator.Infrastructure.Repository.SpringDataJpa.SpringDataPINCodeRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@Transactional

public class PINCodeRepositoryImpl implements PINCodeRepository {

    private final SpringDataPINCodeRepository springDataPINCodeRepository;
    private final PINCodeMapper pinCodeMapper;

    @Autowired
    public PINCodeRepositoryImpl(SpringDataPINCodeRepository springDataPINCodeRepository, PINCodeMapper pinCodeMapper) {
        this.springDataPINCodeRepository = springDataPINCodeRepository;
        this.pinCodeMapper = pinCodeMapper;
    }

    @Override
    public boolean existsByCode(Integer pinCodeValue) {
        return springDataPINCodeRepository.existsByCode(pinCodeValue);
    }

    @Override
    public PINCode save(PINCode pinCode) {
        PINCodeEntity pinCodeEntity = pinCodeMapper.toEntity(pinCode);
        PINCodeEntity savedEntity = springDataPINCodeRepository.save(pinCodeEntity);
        return pinCodeMapper.toModel(savedEntity);
    }

    @Override
    public Optional<PINCode> findByCode(Integer pinCode) {
        Optional<PINCodeEntity> optionalEntity = springDataPINCodeRepository.findByCode(pinCode);
        return Optional.ofNullable(optionalEntity.map(pinCodeMapper::toModel).orElse(null));
    }
}

