package com.nums.nexusums.faculty.model;

import com.nums.nexusums.faculty.types.SemesterType;
import com.nums.nexusums.shared.BaseEntity;
import com.nums.nexusums.user.model.Lecturer;
import jakarta.persistence.*;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@Entity
public class CourseAssignment extends BaseEntity {
    @ManyToOne(optional = false)
    @JoinColumn(name = "course_id")
    private Course course;

    @ManyToOne(optional = false)
    @JoinColumn(name = "lecturer_id")
    private Lecturer lecturer;

    @Column(nullable = false)
    private String academicYear;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SemesterType semester;
}
