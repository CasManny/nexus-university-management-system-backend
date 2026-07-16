package com.nums.nexusums.user.model;

import com.nums.nexusums.faculty.model.Course;
import com.nums.nexusums.faculty.model.CourseAssignment;
import com.nums.nexusums.faculty.model.Department;
import com.nums.nexusums.faculty.model.Faculty;
import com.nums.nexusums.shared.BaseEntity;
import com.nums.nexusums.user.types.StaffDesignation;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Lecturer extends BaseEntity {
    @Column(unique = true, nullable = false)
    private String staffId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StaffDesignation designation;

    @Column(nullable = false, updatable = false)
    private LocalDate employmentDate;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private UserEntity user;

    @OneToOne(mappedBy = "headOfDepartment")
    private Department department;

    @OneToOne(mappedBy = "dean")
    private Faculty faculty;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assigned_department")
    private Department assignedDepartment;

    @Builder.Default
    @OneToMany(mappedBy = "lecturer")
    private List<CourseAssignment> assignments = new ArrayList<>();


}
