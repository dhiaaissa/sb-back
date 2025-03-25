package com.inspark.sabeel.partners.infrastructure.adapter.specification;

import com.inspark.sabeel.partners.infrastructure.entity.PartnerEntity;
import org.springframework.data.jpa.domain.Specification;

public class PartnerSpecification {

    private static final String LOCATION = "location";

    private PartnerSpecification() {}

    public static Specification<PartnerEntity> search(String search) {
        return (root, query, criteriaBuilder) -> {
            String likePattern = "%" + search.toLowerCase() + "%";
            return criteriaBuilder.or(
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("name")), likePattern),
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("contactOccupation")), likePattern),
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("contactEmail")), likePattern),
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("contactPhone")), likePattern),
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("contactName")), likePattern),
                    criteriaBuilder.like(
                            criteriaBuilder.lower(root.get(LOCATION).get("address")), likePattern),
                    criteriaBuilder.like(
                            criteriaBuilder.lower(root.get(LOCATION).get("city")), likePattern),
                    criteriaBuilder.like(
                            criteriaBuilder.lower(root.get(LOCATION).get("state")), likePattern),
                    criteriaBuilder.like(
                            criteriaBuilder.lower(root.get(LOCATION).get("country")), likePattern));
        };
    }

    public static Specification<PartnerEntity> searchByCity(String city) {
        return (root, query, criteriaBuilder) -> {
            String likePattern = "%" + city.toLowerCase() + "%";
            return criteriaBuilder.or(
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("partnerCity")), likePattern));
        };
    }
}
