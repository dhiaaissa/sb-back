package com.inspark.sabeel.dashboard.infrastructure.controller;

import com.inspark.sabeel.dashboard.domain.service.PartnerDashboardService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/dashboard/partners")
public class PartnerDashboardController {

    private final PartnerDashboardService partnerDashboardService;

    @GetMapping("/count")
    public ResponseEntity<Long> getPartnersCount() {
        return ResponseEntity.ok(partnerDashboardService.getPartnersCount());
    }

    @GetMapping("/by-type")
    public ResponseEntity<List<Object[]>> getPartnersByType() {
        return ResponseEntity.ok(partnerDashboardService.getPartnersByType());
    }
}
