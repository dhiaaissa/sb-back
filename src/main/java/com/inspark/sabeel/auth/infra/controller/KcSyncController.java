package com.inspark.sabeel.auth.infra.controller;

import com.inspark.sabeel.auth.domain.service.KcSyncService;
import com.inspark.sabeel.auth.infra.dto.request.KcSyncRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/kc")
@RequiredArgsConstructor
public class KcSyncController {

    private final KcSyncService kcSyncService;

    /**
     * This endpoint is used to sync users from Keycloak to the application's database. please make
     * sure to update the custom keycloak event listener if you change the api endpoint. see : <a
     * href="https://github.com/Oussemasahbeni/keycloak-custom-event-listener">custom-event-listener
     * </a>
     */
    @PostMapping("/sync")
    public ResponseEntity<Boolean> sync(@RequestBody KcSyncRequest request) {
        return ResponseEntity.ok(kcSyncService.syncUser(request));
    }
}
