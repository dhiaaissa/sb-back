package com.inspark.sabeel.survey.infrastructure.dto.response;

import java.util.UUID;

public record OptionDto(UUID id, String value, Integer order, Integer score) {
}
