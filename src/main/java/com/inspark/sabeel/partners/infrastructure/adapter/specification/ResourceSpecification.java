package com.inspark.sabeel.partners.infrastructure.adapter.specification;

import com.inspark.sabeel.partners.infrastructure.entity.FinancialSupportEntity;
import com.inspark.sabeel.partners.infrastructure.entity.PsychologicalSupportEntity;
import com.inspark.sabeel.partners.infrastructure.entity.SocialSupportEntity;
import org.springframework.data.jpa.domain.Specification;

public class ResourceSpecification {
    private ResourceSpecification() {}

    public static Specification<SocialSupportEntity> searchSocialSupport(String search) {
        return (root, query, criteriaBuilder) -> {
            String likePattern = "%" + search.toLowerCase() + "%";
            return criteriaBuilder.or(
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("name")), likePattern),
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("description")), likePattern),
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("city")), likePattern),
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("offeredServices")), likePattern),
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("organizer")), likePattern),
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("address")), likePattern),
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("link")), likePattern));
        };
    }

    public static Specification<FinancialSupportEntity> searchFinancialSupport(String search) {
        return (root, query, criteriaBuilder) -> {
            String likePattern = "%" + search.toLowerCase() + "%";
            return criteriaBuilder.or(
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("name")), likePattern),
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("description")), likePattern),
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("link")), likePattern));
        };
    }

    public static Specification<PsychologicalSupportEntity> searchPsychologicalSupport(String search) {
        return (root, query, criteriaBuilder) -> {
            String likePattern = "%" + search.toLowerCase() + "%";
            return criteriaBuilder.or(
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("name")), likePattern),
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("description")), likePattern),
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("city")), likePattern),
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("offeredServices")), likePattern),
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("target")), likePattern),
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("accessMode")), likePattern),
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("trackingType")), likePattern),
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("duration")), likePattern),
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("responsible")), likePattern));
        };
    }
}
