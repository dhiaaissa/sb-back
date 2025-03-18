package com.inspark.sabeel.dashboard.infrastructure.controller;

import com.inspark.sabeel.dashboard.domain.model.AudienceStats;
import com.inspark.sabeel.dashboard.domain.model.UsersByCity;
import com.inspark.sabeel.dashboard.domain.service.UserDashboardService;
import com.inspark.sabeel.users.infrastructure.entity.UserEntity;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/dashboard/users")
public class UserDashboardController {

    private final UserDashboardService userDashboardService;

    @GetMapping("/count")
    public ResponseEntity<Long> getUsersCount() {
        return ResponseEntity.ok(userDashboardService.getUsersCount());
    }

    @GetMapping("/by-city")
    public ResponseEntity<UsersByCity> getUsersByCity() {
        return ResponseEntity.ok(userDashboardService.getCityStatistics());
    }

    @GetMapping("/by-gender")
    public ResponseEntity<List<AudienceStats>> getUsersByGender() {
        return ResponseEntity.ok(userDashboardService.getGenderStatistics());
    }

    @GetMapping("/by-age")
    public ResponseEntity<List<AudienceStats>> getUsersByAge() {
        return ResponseEntity.ok(userDashboardService.getAgeStatistics());
    }

    @GetMapping("/by-diploma")
    public ResponseEntity<List<AudienceStats>> getUsersByDiploma() {
        return ResponseEntity.ok(userDashboardService.getUsersByDiploma());
    }

    //  @GetMapping("/all")
    //  public ResponseEntity<Map<String, List<AudienceStats>>> getAllStats() {
    //    return ResponseEntity.ok(userDashboardService.getAllStatistics());
    //  }

    @GetMapping("/by-skill")
    public ResponseEntity<List<Object[]>> getUsersBySkill() {
        return ResponseEntity.ok(userDashboardService.getUsersBySkill());
    }

    @GetMapping("/unmatched")
    public ResponseEntity<List<UserEntity>> getUnMatchedUsers() {
        return ResponseEntity.ok(userDashboardService.getUnMatchedUsers());
    }
}
