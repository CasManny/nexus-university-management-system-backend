package com.nums.nexusums.faculty.model;

import com.nums.nexusums.faculty.types.GradeType;
import com.nums.nexusums.shared.BaseEntity;
import com.nums.nexusums.user.model.Student;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EntityListeners(AuditingEntityListener.class)
@Table(
        name = "enrollments",
        uniqueConstraints = @UniqueConstraint(name = "student_course", columnNames = {"course_id", "student_id"})
)
public class EnrolledCourse extends BaseEntity {

    private Double score;

    @Enumerated(EnumType.STRING)
    private GradeType grade;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "course_id")
    private Course course;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id")
    private Student student;

    @Column(nullable = false)
    private String academicYear;
}
