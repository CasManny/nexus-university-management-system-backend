package com.nums.nexusums.specification;

import com.nums.nexusums.faculty.model.CourseAssignment;
import com.nums.nexusums.faculty.types.SemesterType;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class CourseAssignmentSpecification {
    public static Specification<CourseAssignment> filterCourseAssignment(UUID lecturerId, SemesterType semester, String year) {
        return ((root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();
            if(lecturerId != null) {
                predicates.add(criteriaBuilder.equal(root.get("lecturer").get("id"), lecturerId));
            }
            if(semester != null) {
                predicates.add(criteriaBuilder.equal(root.get("semester"), semester));
            }
            if(year != null && !year.trim().isEmpty()) {
                predicates.add(criteriaBuilder.equal(root.get("academicYear"), year));
            }
            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        });
    }
}
