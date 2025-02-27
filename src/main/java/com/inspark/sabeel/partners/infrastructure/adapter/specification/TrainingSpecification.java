package com.inspark.sabeel.partners.infrastructure.adapter.specification;

import com.inspark.sabeel.partners.infrastructure.entity.OpportunityEntity;
import com.inspark.sabeel.partners.infrastructure.entity.TrainingEntity;
import org.springframework.data.jpa.domain.Specification;

public class TrainingSpecification {

  private TrainingSpecification() {}

  public static Specification<TrainingEntity> search(String search) {
    return (root, query, criteriaBuilder) -> {
      String likePattern = "%" + search.toLowerCase() + "%";
      return criteriaBuilder.or(
          criteriaBuilder.like(criteriaBuilder.lower(root.get("title")), likePattern),
          criteriaBuilder.like(criteriaBuilder.lower(root.get("description")), likePattern));
    };
  }
}
