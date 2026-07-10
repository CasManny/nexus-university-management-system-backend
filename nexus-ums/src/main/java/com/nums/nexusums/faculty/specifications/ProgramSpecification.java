package com.nums.nexusums.faculty.specifications;

import com.nums.nexusums.faculty.model.Program;
import com.nums.nexusums.faculty.types.DegreeType;
import com.nums.nexusums.shared.StatusType;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class ProgramSpecification {
    public static Specification<Program> filterProgram(
            String name,
            StatusType status,
            DegreeType degree,
            UUID departmentId
    ) {
        return ((root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();
            if(name != null && !name.trim().isEmpty()) {
                String likePattern = "%" + name.toLowerCase() + "%";
                Predicate nameMatch = criteriaBuilder.like(criteriaBuilder.lower(root.get("name")), likePattern);
                predicates.add(nameMatch);
            }

            if(status != null) {
                predicates.add(criteriaBuilder.equal(root.get("status"), status));
            }

            if(degree != null) {
                predicates.add(criteriaBuilder.equal(root.get("degree"), degree));
            }

            if(departmentId != null) {
                predicates.add(criteriaBuilder.equal(root.get("department").get("id"), departmentId));
            }

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        });
    }
}
