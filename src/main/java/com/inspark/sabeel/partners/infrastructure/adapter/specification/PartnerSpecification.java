package com.inspark.sabeel.partners.infrastructure.adapter.specification;

import com.inspark.sabeel.partners.infrastructure.entity.PartnerEntity;
import org.springframework.data.jpa.domain.Specification;

public class PartnerSpecification {
  private static final String CONTACT = "contact";

  public static Specification<PartnerEntity> search(String search) {
    return (root, query, criteriaBuilder) -> {
      String likePattern = "%" + search.toLowerCase() + "%";
      return criteriaBuilder.or(
          criteriaBuilder.like(criteriaBuilder.lower(root.get("name")), likePattern),
          criteriaBuilder.like(criteriaBuilder.lower(root.get("city")), likePattern),
          criteriaBuilder.like(criteriaBuilder.lower(root.get("address")), likePattern),
          criteriaBuilder.like(criteriaBuilder.lower(root.get(CONTACT).get("name")), likePattern),
          criteriaBuilder.like(
              criteriaBuilder.lower(root.get(CONTACT).get("occupation")), likePattern),
          criteriaBuilder.like(criteriaBuilder.lower(root.get(CONTACT).get("phone")), likePattern),
          criteriaBuilder.like(criteriaBuilder.lower(root.get(CONTACT).get("email")), likePattern));
    };
  }
}
