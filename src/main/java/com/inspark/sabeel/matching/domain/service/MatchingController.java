package com.inspark.sabeel.matching.domain.service;

import com.inspark.sabeel.users.infrastructure.entity.UserEntity;
import com.inspark.sabeel.users.infrastructure.repository.UserRepository;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/matching")
@Tag(name = "Matching", description = "Matching API")
@RequiredArgsConstructor
public class MatchingController {

  private final MatchingService matchingService;
  private final UserRepository userRepository;

  @GetMapping("/job-offers")
  public ResponseEntity<MatchingList<MatchedJobOfferDto>> findAll() {
    UserEntity user =
        this.userRepository.findById(UUID.fromString("e7a638ff-dc04-4f55-9e91-34a86ec2270c")).get();
    MatchingList<MatchedJobOfferDto> jobOffers = this.matchingService.matchJobOffers(user, 10);
    return ResponseEntity.ok(jobOffers);
  }
}
