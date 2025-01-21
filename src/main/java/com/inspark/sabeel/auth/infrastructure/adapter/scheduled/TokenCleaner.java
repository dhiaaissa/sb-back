package com.inspark.sabeel.auth.infrastructure.adapter.scheduled;

import com.inspark.sabeel.auth.infrastructure.repository.TokenRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
@Log4j2
public class TokenCleaner {

  private final TokenRepository tokenRepository;

  /** Scheduled task to clean used tokens every day at midnight */
  @Scheduled(cron = "0 0 0 * * *")
  public void cleanTokens() {
    log.info("Cleaning used tokens");
    tokenRepository.deleteByUsedTrue();
  }
}
