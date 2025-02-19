package com.inspark.sabeel.profilling.infrastructure.controller;

import com.inspark.sabeel.profilling.domain.port.input.UserProfileServicePort;
import com.inspark.sabeel.profilling.infrastructure.dto.request.UserProfileRequestDTO;
import com.inspark.sabeel.profilling.infrastructure.dto.response.UserProfileResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/api/v1/generate")
@RestController
@RequiredArgsConstructor
public class UserProfileController {
    private final UserProfileServicePort userProfileServicePort;

    @PostMapping("/upload")
    public UserProfileResponseDTO uploadUserProfile(@RequestBody UserProfileRequestDTO userProfileRequestDTO) {
        return userProfileServicePort.saveUserProfile(userProfileRequestDTO);
    }
}