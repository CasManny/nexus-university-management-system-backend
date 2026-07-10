package com.nums.nexusums.faculty.model;

import com.nums.nexusums.faculty.types.SemesterType;
import com.nums.nexusums.shared.BaseEntity;
import com.nums.nexusums.shared.Level;
import com.nums.nexusums.shared.StatusType;
import com.nums.nexusums.user.model.Lecturer;
import com.nums.nexusums.user.model.Student;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Course extends BaseEntity {
    @Column(unique = true, nullable = false)
    private String code;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private SemesterType semester;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusType status = StatusType.ACTIVE;

    @Column(nullable = false)
    private double unit;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Level level;

    @ManyToOne
    @JoinColumn(name = "programme_id", nullable = false)
    private Program program;

    @Builder.Default
    @ManyToMany
    @JoinTable(
            name = "course_lecturers",
            joinColumns = @JoinColumn(name = "course_id"),
            inverseJoinColumns = @JoinColumn(name = "lecturer_id")

    )
    private List<Lecturer> lecturers = new ArrayList<>();

    @OneToMany(mappedBy = "course")
    private List<EnrolledCourse> enrollments = new ArrayList<>();
}
