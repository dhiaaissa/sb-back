package com.inspark.sabeel.gamification.infra.utils;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import java.util.*;
import java.util.stream.Collectors;

@Converter
public class UUIDListConverter implements AttributeConverter<List<UUID>, String> {

  private static final String DELIMITER = ",";

  @Override
  public String convertToDatabaseColumn(List<UUID> attribute) {
    if (attribute == null || attribute.isEmpty()) {
      return null;
    }
    return attribute.stream().map(UUID::toString).collect(Collectors.joining(DELIMITER));
  }

  @Override
  public List<UUID> convertToEntityAttribute(String dbData) {
    if (dbData == null || dbData.isEmpty()) {
      return new ArrayList<>();
    }
    return Arrays.stream(dbData.split(DELIMITER))
        .map(UUID::fromString)
        .collect(Collectors.toList());
  }
}
