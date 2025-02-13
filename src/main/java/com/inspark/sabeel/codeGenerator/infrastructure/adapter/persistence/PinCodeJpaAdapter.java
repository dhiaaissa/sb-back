package com.inspark.sabeel.codeGenerator.infrastructure.adapter.persistence;

import com.inspark.sabeel.codeGenerator.domain.model.PINCode;
import com.inspark.sabeel.codeGenerator.domain.port.output.PINCodes;
import com.inspark.sabeel.codeGenerator.infrastructure.entity.PINCodeEntity;
import com.inspark.sabeel.codeGenerator.infrastructure.mapper.PINCodeMapper;
import com.inspark.sabeel.codeGenerator.infrastructure.repository.PINCodeRepository;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PinCodeJpaAdapter implements PINCodes {

  private final PINCodeRepository pinCodeRepository;
  private final PINCodeMapper pinCodeMapper;

  @Override
  public boolean existsByCode(String code) {
    return this.pinCodeRepository.existsByCode(code);
  }

  @Override
  public PINCode save(PINCode pinCode) {
    PINCodeEntity pinCodeEntity = this.pinCodeMapper.toEntity(pinCode);
    return this.pinCodeMapper.toModel(this.pinCodeRepository.save(pinCodeEntity));
  }

  @Override
  public Optional<PINCode> findByCode(String code) {
    return this.pinCodeRepository.findByCode(code).map(this.pinCodeMapper::toModel);
  }
}
