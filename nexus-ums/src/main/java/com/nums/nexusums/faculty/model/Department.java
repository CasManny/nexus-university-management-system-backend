package com.nums.nexusums.faculty.model;

import com.nums.nexusums.shared.BaseEntity;
import com.nums.nexusums.shared.StatusType;
import com.nums.nexusums.user.model.Lecturer;
import com.nums.nexusums.user.model.Student;
import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Department extends BaseEntity {
    @Column(unique = true, nullable = false)
    private String name;

    @Column(unique = true, nullable = false, length = 10)
    private String code;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusType status = StatusType.ACTIVE;

    @OneToOne
    @JoinColumn(name = "hod_id", unique = true)
    private Lecturer headOfDepartment;

    @ManyToOne
    @JoinColumn(name = "faculty_id", nullable = false)
    private Faculty faculty;

    @Builder.Default
    @OneToMany(mappedBy = "department", orphanRemoval = true)
    private Set<Program> programs = new HashSet<>();

    @Builder.Default
    @OneToMany(mappedBy = "department", orphanRemoval = true)
    private Set<Student> students = new HashSet<>();

    @OneToMany(mappedBy = "assignedDepartment")
    private Set<Lecturer> lecturers = new HashSet<>();

    public void addStudentToDepartment(Student student) {
        if(student != null) {
            this.students.add(student);
            student.setDepartment(this);
        }
    }

    public void removeStudentFromDepartment(Student student) {
        if(student != null) {
            this.students.remove(student);
            student.setDepartment(null);
        }
    }

}
