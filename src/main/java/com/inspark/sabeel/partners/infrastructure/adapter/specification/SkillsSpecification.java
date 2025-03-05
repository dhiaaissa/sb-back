package com.inspark.sabeel.partners.infrastructure.adapter.specification;

import com.inspark.sabeel.partners.infrastructure.entity.SkillEntity;
import org.springframework.data.jpa.domain.Specification;

public class SkillsSpecification {

    private SkillsSpecification() {}

    public static Specification<SkillEntity> search(String search) {
        return (root, query, criteriaBuilder) -> {
            String likePattern = "%" + search.toLowerCase() + "%";
            return criteriaBuilder.or(criteriaBuilder.like(criteriaBuilder.lower(root.get("name")), likePattern));
        };
    }
}
