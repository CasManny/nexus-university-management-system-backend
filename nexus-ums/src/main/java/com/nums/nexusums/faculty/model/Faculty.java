package com.nums.nexusums.faculty.model;

import com.nums.nexusums.shared.BaseEntity;
import com.nums.nexusums.user.model.Lecturer;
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
public class Faculty extends BaseEntity {
    @Column(unique = true, nullable = false)
    private String name;

    @OneToOne
    @JoinColumn(name = "lecturer_id", unique = true)
    private Lecturer dean;

    @Builder.Default
    @OneToMany(mappedBy = "faculty", orphanRemoval = true, cascade = CascadeType.ALL)
    private Set<Department> departments = new HashSet<>();

    public void addDepartment(Department department) {
        if(department != null) {
            this.departments.add(department);
            department.setFaculty(this);
        }
    }

    public void removeDepartment(Department department) {
        if(department != null) {
            this.departments.remove(department);
            department.setFaculty(null);
        }
    }
}
