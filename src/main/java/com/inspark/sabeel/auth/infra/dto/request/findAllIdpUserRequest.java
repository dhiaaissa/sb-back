package com.inspark.sabeel.auth.infra.dto.request;

import com.inspark.sabeel.shared.validators.NotEmptyCollection;
import java.util.List;

public record findAllIdpUserRequest(
    @NotEmptyCollection List<String> roles, String search, int page, int size) {}
