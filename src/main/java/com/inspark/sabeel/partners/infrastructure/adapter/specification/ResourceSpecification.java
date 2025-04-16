package com.inspark.sabeel.partners.infrastructure.adapter.specification;

import com.inspark.sabeel.partners.domain.enums.PsychologicalSupportTag;
import com.inspark.sabeel.partners.domain.enums.resources.SocialSupportType;
import com.inspark.sabeel.partners.infrastructure.entity.FinancialSupportEntity;
import com.inspark.sabeel.partners.infrastructure.entity.PsychologicalSupportEntity;
import com.inspark.sabeel.partners.infrastructure.entity.SocialSupportEntity;
import jakarta.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.springframework.data.jpa.domain.Specification;

public class ResourceSpecification {
    private ResourceSpecification() {}

    public static Specification<SocialSupportEntity> searchSocialSupport(String search, SocialSupportType type) {
        return (root, query, criteriaBuilder) -> {
            String likePattern = "%" + search.toLowerCase() + "%";
            List<Predicate> predicates = new ArrayList<>();

            predicates.add(criteriaBuilder.or(
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("name")), likePattern),
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("description")), likePattern),
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("resourceCity")), likePattern),
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("offeredServices")), likePattern),
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("organizer")), likePattern),
                    criteriaBuilder.like(
                            criteriaBuilder.lower(root.get("location").get("address")), likePattern),
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("link")), likePattern)));

            if (type != null) {
                predicates.add(criteriaBuilder.equal(root.get("type"), type));
            }

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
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
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("resourceCity")), likePattern),
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("target")), likePattern),
                    criteriaBuilder.like(
                            criteriaBuilder.lower(root.get("location").get("address")), likePattern),
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("responsible")), likePattern));
        };
    }

    public static Specification<PsychologicalSupportEntity> filterByTags(Set<PsychologicalSupportTag> tags) {
        return (root, query, criteriaBuilder) -> {
            if (tags == null || tags.isEmpty()) {
                return criteriaBuilder.conjunction();
            }

            List<Predicate> predicates = new ArrayList<>();
            for (PsychologicalSupportTag tag : tags) {
                // Use isMember to check if tag is in the collection of tags for the entity
                predicates.add(criteriaBuilder.isMember(tag, root.get("tags")));
            }
            return criteriaBuilder.or(predicates.toArray(new Predicate[0]));
        };
    }
}
