package com.inspark.sabeel.partners.infrastructure.adapter.specification;

import com.inspark.sabeel.partners.infrastructure.entity.OpportunityEntity;
import org.springframework.data.jpa.domain.Specification;

public class OpportunitySpecification {
    public static Specification<OpportunityEntity> search(String search) {
        return (root, query, criteriaBuilder) -> {
            String likePattern = "%" + search.toLowerCase() + "%";
            return criteriaBuilder.or(
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("title")), likePattern),
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("description")), likePattern));
        };
    }
}
