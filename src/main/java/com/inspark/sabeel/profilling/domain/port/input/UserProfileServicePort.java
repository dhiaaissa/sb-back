package com.inspark.sabeel.profilling.domain.port.input;

import com.inspark.sabeel.profilling.infrastructure.dto.request.UserProfileRequestDTO;
import com.inspark.sabeel.profilling.infrastructure.dto.response.UserProfileResponseDTO;


public interface UserProfileServicePort {
    UserProfileResponseDTO saveUserProfile(UserProfileRequestDTO userProfileRequestDTO);
}
