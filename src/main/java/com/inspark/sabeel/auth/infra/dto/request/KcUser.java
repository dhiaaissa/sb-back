package com.inspark.sabeel.auth.infra.dto.request;

import com.inspark.sabeel.auth.domain.enums.SyncActions;

public record KcUser(
    String id,
    String userName,
    String email,
    String firstName,
    String lastName,
    SyncActions action) {}
