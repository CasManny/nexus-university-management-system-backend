package com.nums.nexusums.faculty.model;

import com.nums.nexusums.faculty.types.DegreeType;
import com.nums.nexusums.shared.BaseEntity;
import com.nums.nexusums.shared.StatusType;
import com.nums.nexusums.user.model.Application;
import com.nums.nexusums.user.model.Student;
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
public class Program extends BaseEntity {
    @Column(unique = true, nullable = false)
    private String name;

    @Column(nullable = false)
    private Integer duration;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusType status = StatusType.ACTIVE;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DegreeType degree;

    @ManyToOne
    @JoinColumn(name = "department_id", nullable = false)
    private Department department;

    @Builder.Default
    @OneToMany(mappedBy = "programmeApplied")
    private List<Application> applications = new ArrayList<>();


    @Builder.Default
    @OneToMany(mappedBy = "enrolledProgram")
    private Set<Student> students = new HashSet<>();

    @Builder.Default
    @OneToMany(mappedBy = "program")
    private List<Course> courses = new ArrayList<>();

}
