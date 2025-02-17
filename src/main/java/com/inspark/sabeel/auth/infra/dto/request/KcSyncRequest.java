package com.inspark.sabeel.auth.infra.dto.request;

import com.inspark.sabeel.auth.domain.enums.SyncActions;
import jakarta.annotation.Nullable;

public record KcSyncRequest(
    String id,
    String userName,
    String email,
    String firstName,
    String lastName,
    @Nullable String pincode,
    SyncActions action) {}
