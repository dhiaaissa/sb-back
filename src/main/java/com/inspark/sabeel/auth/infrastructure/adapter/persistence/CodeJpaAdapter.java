package com.inspark.sabeel.auth.infrastructure.adapter.persistence;

import com.inspark.sabeel.auth.domain.enums.CodeStatus;
import com.inspark.sabeel.auth.domain.enums.CodeType;
import com.inspark.sabeel.auth.domain.model.AuthCode;
import com.inspark.sabeel.auth.domain.port.output.Codes;
import com.inspark.sabeel.auth.infrastructure.mapper.CodeMapper;
import com.inspark.sabeel.auth.infrastructure.repository.CodeRepository;
import com.inspark.sabeel.exception.GenericException;
import com.inspark.sabeel.shared.annotation.PersistenceAdapter;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;

@PersistenceAdapter
@RequiredArgsConstructor
@Log4j2
public class CodeJpaAdapter implements Codes {

  private static final String CODE_NOT_FOUND = "Code not found";
  private final CodeRepository codeRepository;
  private final CodeMapper codeMapper;

  @Override
  public void save(AuthCode authCode) {
    log.info("Saving code for user: {}", authCode.getUserId());
    var codeEntity = codeMapper.toCodeEntity(authCode);
    codeRepository.save(codeEntity);
    log.info("Code saved successfully for user: {}", authCode.getUserId());
  }

  @Override
  public void saveAll(List<AuthCode> authCodes) {
    log.info("Saving codes");
    var codeEntities = codeMapper.toCodeEntities(authCodes);
    codeRepository.saveAll(codeEntities);
    log.info("Codes saved successfully");
  }

  @Override
  public Optional<AuthCode> findByCode(String code) {
    log.info("Finding code: {}", code);
    return codeRepository
        .findByCode(code)
        .map(codeMapper::toCode)
        .or(
            () -> {
              log.error(CODE_NOT_FOUND + ": {}", code);
              throw new GenericException(GenericException.GenericExceptionType.GENERIC);
            });
  }

  @Override
  public void update(AuthCode authCode) {
    log.info("Updating code for user: {}", authCode.getUserId());
    var codeEntity = codeMapper.toCodeEntity(authCode);
    codeRepository.save(codeEntity);
    log.info("Code updated successfully for user: {}", authCode.getUserId());
  }

  @Override
  public AuthCode findByUserId(UUID userId) {
    log.info("Finding code for user: {}", userId);
    return codeRepository
        .findByUserId(userId)
        .map(codeMapper::toCode)
        .orElseThrow(
            () -> {
              log.error("Code not found for user: {}", userId);
              return new GenericException(GenericException.GenericExceptionType.GENERIC);
            });
  }

  @Override
  public List<AuthCode> findByUserIdAndStatus(UUID userId, CodeStatus status, CodeType type) {
    log.info("Finding code for user: {} with status: {}", userId, status);
    return codeMapper.toCodes(codeRepository.findByUserIdAndStatusAndType(userId, status, type));
  }

  @Override
  public AuthCode deleteByCode(UUID code) {
    log.info("Deleting code: {}", code);
    var codeEntity =
        codeRepository
            .findById(code)
            .orElseThrow(
                () -> {
                  log.error(CODE_NOT_FOUND + ": {}", code);
                  return new GenericException(GenericException.GenericExceptionType.GENERIC);
                });
    codeRepository.delete(codeEntity);
    log.info("Code deleted successfully: {}", code);
    return codeMapper.toCode(codeEntity);
  }
}
