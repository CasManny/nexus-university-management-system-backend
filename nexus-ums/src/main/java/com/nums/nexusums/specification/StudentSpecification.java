package com.nums.nexusums.specification;

import com.nums.nexusums.shared.Level;
import com.nums.nexusums.user.model.Student;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class StudentSpecification {

    public static Specification<Student> filterStudent(
            String matricNo,
            UUID programId,
            Level level,
            Integer admissionSession
    ) {
        return (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (matricNo != null && !matricNo.trim().isEmpty()) {
                String pattern = "%" + matricNo.trim().toLowerCase() + "%";
                predicates.add(criteriaBuilder.like(criteriaBuilder.lower(root.get("matricNo")), pattern));
            }

            if (programId != null) {
                predicates.add(criteriaBuilder.equal(root.get("enrolledProgram").get("id"), programId));
            }

            if (level != null) {
                predicates.add(criteriaBuilder.equal(root.get("currentLevel"), level));
            }

            if (admissionSession != null) {
                predicates.add(criteriaBuilder.equal(root.get("admissionSession"), admissionSession));
            }

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }
}
