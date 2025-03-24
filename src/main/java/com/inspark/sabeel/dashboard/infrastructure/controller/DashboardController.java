package com.inspark.sabeel.dashboard.infrastructure.controller;

import com.inspark.sabeel.dashboard.domain.model.DashboardSummary;
import com.inspark.sabeel.dashboard.domain.model.DomainStatistics;
import com.inspark.sabeel.dashboard.domain.model.MatchingStats;
import com.inspark.sabeel.dashboard.domain.model.Statistics;
import com.inspark.sabeel.dashboard.domain.service.CommonDashboardService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/dashboard")
public class DashboardController {

    private final CommonDashboardService commonDashboardService;

    @GetMapping("/summary")
    public DashboardSummary getDashboardSummary() {
        return commonDashboardService.getDashboardSummary();
    }

    @GetMapping("/matching-stats")
    public MatchingStats getMatchingStatistics() {
        return commonDashboardService.getAllMatchingStats();
    }

    @GetMapping("/matching/by-domain")
    public ResponseEntity<List<DomainStatistics>> getMatchedJobOffersByDomain() {
        return ResponseEntity.ok(commonDashboardService.getMatchedJobOffersByDomain());
    }

    @GetMapping("/matching/job-offers/by-city")
    public ResponseEntity<List<Statistics>> getMatchedJobOffersByCity() {
        return ResponseEntity.ok(commonDashboardService.getMatchedJobOffersByCity());
    }
}
