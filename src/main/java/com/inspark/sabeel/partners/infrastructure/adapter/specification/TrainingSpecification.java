package com.inspark.sabeel.partners.infrastructure.adapter.specification;

import com.inspark.sabeel.partners.infrastructure.entity.TrainingEntity;
import jakarta.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.domain.Specification;

public class TrainingSpecification {

    private TrainingSpecification() {}

    public static Specification<TrainingEntity> search(String search, UUID partnerId) {
        return (root, query, criteriaBuilder) -> {
            String likePattern = "%" + search.toLowerCase() + "%";

            List<Predicate> predicates = new ArrayList<>();

            predicates.add(criteriaBuilder.or(
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("title")), likePattern),
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("description")), likePattern)));

            if (partnerId != null) {
                predicates.add(criteriaBuilder.equal(root.get("partner").get("id"), partnerId));
            }

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }
}
