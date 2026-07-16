package com.nums.nexusums.user.model;

import com.nums.nexusums.faculty.model.Course;
import com.nums.nexusums.faculty.model.Department;
import com.nums.nexusums.faculty.model.EnrolledCourse;
import com.nums.nexusums.faculty.model.Program;
import com.nums.nexusums.shared.BaseEntity;
import com.nums.nexusums.shared.Level;
import com.nums.nexusums.user.types.StudentStatus;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(
        name = "students",
        indexes = {
                @Index(name = "idx_student_matric_no", columnList = "matric_no"),
                @Index(name = "idx_student_program_level", columnList = "program_id, current_level")
        }
)
public class Student extends BaseEntity {
    @Column(nullable = false, unique = true, name = "matric_no")
    private String matricNo;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, name = "current_level")
    private Level currentLevel;

    @Column(nullable = false, name = "current_semester")
    private String currentSemester;

    @Builder.Default
    @Column(name = "current_gpa")
    private double currentGpa = 0.0;

    @Column(nullable = false, name = "admission_session")
    private int admissionSession;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StudentStatus status = StudentStatus.ACTIVE;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private UserEntity user;

    @ManyToOne
    @JoinColumn(name = "program_id", nullable = false)
    private Program enrolledProgram;

    @Builder.Default
    @OneToMany(mappedBy = "student")
    private List<EnrolledCourse> enrolledCourses = new ArrayList<>();


}
