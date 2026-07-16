package com.nums.nexusums.specification;

import com.nums.nexusums.faculty.model.EnrolledCourse;
import com.nums.nexusums.faculty.types.SemesterType;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.UUID;

public class EnrolledCourseSpecification {
    public static Specification<EnrolledCourse> filterEnrolledCourse(
            Set<UUID> courseIds,
            String academicYear,
            SemesterType semester,
            String studentName,
            String courseCode
    ) {
        return ((root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();
            if(courseIds != null && !courseIds.isEmpty()) {
                predicates.add(root.get("course").get("id").in(courseIds));
            }
            if(semester != null) {
                predicates.add(criteriaBuilder.equal(root.get("course").get("semester"), semester));
            }
            if(academicYear != null && !academicYear.trim().isEmpty()) {
                predicates.add(criteriaBuilder.equal(root.get("academicYear"), academicYear));
            }
            if(studentName != null && !studentName.trim().isEmpty()) {
                Join<Object, Object> userJoin = root.join("student").join("user");
                String likePattern = "%" + studentName.toLowerCase() + "%";
                predicates.add(criteriaBuilder.like(criteriaBuilder.lower(userJoin.get("fullName")),likePattern));
            }

            if (courseCode != null && !courseCode.trim().isEmpty()) {
                predicates.add(criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("course").get("code")),
                        "%" + courseCode.toLowerCase() + "%"
                ));
            }

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        });
    }
}
