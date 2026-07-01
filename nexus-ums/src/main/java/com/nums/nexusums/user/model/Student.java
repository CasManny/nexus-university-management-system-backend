package com.nums.nexusums.user.model;

import com.nums.nexusums.faculty.model.Department;
import com.nums.nexusums.shared.BaseEntity;
import com.nums.nexusums.shared.Level;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Student extends BaseEntity {
    @Column(nullable = false, unique = true)
    private String matricNo;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Level currentLevel;

    @Column(nullable = false)
    private String currentSemester;

    @Builder.Default
    private double currentGpa = 0.0;

    @Column(nullable = false)
    private int admissionSession;

    @Builder.Default
    private boolean expelled = false;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private UserEntity user;

    @ManyToOne
    @JoinColumn(name = "department_id", nullable = false)
    private Department department;
}
