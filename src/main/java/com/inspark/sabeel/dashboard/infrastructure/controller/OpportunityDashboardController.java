package com.inspark.sabeel.dashboard.infrastructure.controller;

import com.inspark.sabeel.dashboard.domain.model.OpportunitiesByCity;
import com.inspark.sabeel.dashboard.domain.service.OpportunityDashboardService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/dashboard/opportunities")
public class OpportunityDashboardController {

    private final OpportunityDashboardService opportunityDashboardService;

    @GetMapping("/count/by-city")
    public ResponseEntity<OpportunitiesByCity> getCountByCity() {
        return ResponseEntity.ok(opportunityDashboardService.getCountByCity());
    }

    @GetMapping("/job-offers/count")
    public ResponseEntity<Long> getJobOffersCount() {
        return ResponseEntity.ok(opportunityDashboardService.getJobOffersCount());
    }

    @GetMapping("/trainings/count")
    public ResponseEntity<Long> getTrainingsCount() {
        return ResponseEntity.ok(opportunityDashboardService.getTrainingsCount());
    }

    @GetMapping("/job-offers/by-city")
    public ResponseEntity<List<Object[]>> getJobOffersByCity() {
        return ResponseEntity.ok(opportunityDashboardService.getJobOffersByCity());
    }

    @GetMapping("/trainings/by-city")
    public ResponseEntity<List<Object[]>> getTrainingsByCity() {
        return ResponseEntity.ok(opportunityDashboardService.getTrainingsByCity());
    }
}
