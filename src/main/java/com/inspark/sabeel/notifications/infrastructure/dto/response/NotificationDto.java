package com.inspark.sabeel.notifications.infrastructure.dto.response;

import com.inspark.sabeel.notifications.domain.enums.NotificationType;
import java.time.Instant;
import java.util.Map;

public record NotificationDto(
        String id,
        String userId,
        Boolean isRead,
        Map<String, Object> data,
        NotificationType type,
        Instant createdAt,
        Instant updatedAt) {}
