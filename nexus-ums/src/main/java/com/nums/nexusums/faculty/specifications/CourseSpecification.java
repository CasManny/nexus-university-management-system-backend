package com.nums.nexusums.faculty.specifications;

import com.nums.nexusums.faculty.dto.request.CourseFilterCriteria;
import com.nums.nexusums.faculty.model.Course;
import com.nums.nexusums.faculty.types.SemesterType;
import com.nums.nexusums.shared.Level;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class CourseSpecification {
    public static Specification<Course> filterCourse(String code, String title, SemesterType semester, Level level, UUID programId) {
        return ((root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();
            if(code != null && !code.trim().isEmpty()) {
                String likePattern = "%" + code.toLowerCase() + "%";
                Predicate codeMatch = criteriaBuilder.like(criteriaBuilder.lower(root.get("code")), likePattern);
                predicates.add(codeMatch);
            }
            if(title != null && !title.trim().isEmpty()) {
                String likePattern = "%" + title.toLowerCase() + "%";
                Predicate titleMatch = criteriaBuilder.like(criteriaBuilder.lower(root.get("title")), likePattern);
                predicates.add(titleMatch);
            }
            if(semester != null) {
                predicates.add(criteriaBuilder.equal(root.get("semester"), semester));
            }

            if(level != null) {
                predicates.add(criteriaBuilder.equal(root.get("level"), level));
            }

            if(programId != null) {
                predicates.add(criteriaBuilder.equal(root.get("program").get("id"), programId));
            }
            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        });
    }
}
