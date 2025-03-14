package com.inspark.sabeel.directory.infrastructure.adapter.specification;

import com.inspark.sabeel.directory.infrastructure.entity.DirectoryEntity;
import org.springframework.data.jpa.domain.Specification;

public class DirectorySpecification {

    private DirectorySpecification() {}

    public static Specification<DirectoryEntity> search(String search) {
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
