package com.inspark.sabeel.psychologist.infrastructure.adapter.specification;

import com.inspark.sabeel.psychologist.infrastructure.entity.PsychologistEntity;
import org.springframework.data.jpa.domain.Specification;

public class PsychologistSpecification {

    private PsychologistSpecification() {}

    public static Specification<PsychologistEntity> search(String search) {
        return (root, query, criteriaBuilder) -> {
            String likePattern = "%" + search.toLowerCase() + "%";
            return criteriaBuilder.or(
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("firstName")), likePattern),
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("lastName")), likePattern),
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("email")), likePattern),
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("phoneNumber")), likePattern));
        };
    }
}
