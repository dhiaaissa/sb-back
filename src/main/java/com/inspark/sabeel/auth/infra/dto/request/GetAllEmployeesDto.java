package com.inspark.sabeel.auth.infra.dto.request;

import com.inspark.sabeel.shared.validators.NotEmptyCollection;
import java.util.List;

public record GetAllEmployeesDto(@NotEmptyCollection List<String> roles) {}
