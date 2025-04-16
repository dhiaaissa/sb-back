package com.inspark.sabeel.gamification.infra.mapper;

import com.inspark.sabeel.gamification.domain.model.Points;
import com.inspark.sabeel.gamification.infra.dto.Response.PointsResponseDTO;
import com.inspark.sabeel.gamification.infra.entities.PointsEntity;
import com.inspark.sabeel.shared.CycleAvoidingMappingContext;
import org.mapstruct.Context;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public abstract class PointsMapper {

  public abstract PointsEntity mapToPointsEntity(
      Points points, @Context CycleAvoidingMappingContext cycleAvoidingMappingContext);

  public abstract Points mapToPoints(
      PointsEntity pointsEntity, @Context CycleAvoidingMappingContext cycleAvoidingMappingContext);

  public abstract PointsResponseDTO mapToPointsResponseDTO(
      Points points, @Context CycleAvoidingMappingContext cycleAvoidingMappingContext);

  public PointsEntity toPointsEntity(Points points) {
    return mapToPointsEntity(points, new CycleAvoidingMappingContext());
  }

  public Points toPoints(PointsEntity pointsEntity) {
    return mapToPoints(pointsEntity, new CycleAvoidingMappingContext());
  }

  public abstract PointsResponseDTO toPointsResponseDTO(Points points);
}
