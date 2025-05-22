package com.inspark.sabeel.favorite.infrastructure.mapper;

import com.inspark.sabeel.favorite.domain.model.Favorite;
import com.inspark.sabeel.favorite.infrastructure.dto.request.FavoriteRequestDTO;
import com.inspark.sabeel.favorite.infrastructure.dto.response.FavoriteResponseDTO;
import com.inspark.sabeel.favorite.infrastructure.entity.FavoriteEntity;
import com.inspark.sabeel.shared.CycleAvoidingMappingContext;
import org.mapstruct.Context;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public abstract class FavoriteMapper {

  public abstract FavoriteEntity mapToEntity(
      Favorite favorite, @Context CycleAvoidingMappingContext cycleAvoidingMappingContext);

  @Mapping(target = "user.id", source = "users.id")
  public abstract Favorite mapToModel(
      FavoriteEntity entity, @Context CycleAvoidingMappingContext cycleAvoidingMappingContext);

  public FavoriteEntity toEntity(Favorite favorite) {
    return mapToEntity(favorite, new CycleAvoidingMappingContext());
  }

  public Favorite toModel(FavoriteEntity entity) {
    return mapToModel(entity, new CycleAvoidingMappingContext());
  }

  public abstract Favorite toModel(FavoriteRequestDTO dto);

  @Mapping(target = "userId", source = "user.id")
  public abstract FavoriteResponseDTO mapToResponseDto(
      Favorite favorite, @Context CycleAvoidingMappingContext cycleAvoidingMappingContext);

  public FavoriteResponseDTO toResponseDto(Favorite favorite) {
    return mapToResponseDto(favorite, new CycleAvoidingMappingContext());
  }
}
