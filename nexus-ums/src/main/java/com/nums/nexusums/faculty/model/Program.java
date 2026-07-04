package com.nums.nexusums.faculty.model;

import com.nums.nexusums.faculty.types.DegreeType;
import com.nums.nexusums.shared.BaseEntity;
import com.nums.nexusums.shared.StatusType;
import com.nums.nexusums.user.model.Applicant;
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
    @JoinColumn(name = "department_id")
    private Department department;

    @OneToMany(mappedBy = "programmeApplied")
    private List<Applicant> applicants = new ArrayList<>();

}
