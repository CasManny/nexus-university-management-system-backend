package com.nums.nexusums.user.model;

import com.nums.nexusums.faculty.model.Program;
import com.nums.nexusums.shared.BaseEntity;
import com.nums.nexusums.user.types.ApplicationStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(
        name = "applicants",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_user_per_year",
                        columnNames = {"user_id", "admission_year"}
                )
        }
)
public class Application extends BaseEntity {

    @Column(name = "application_reference", unique = true, nullable = false)
    private String applicationReference;

    @Column(name = "admission_year", nullable = false)
    private int admissionYear;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ApplicationStatus applicationStatus;

    @Column(name = "jamb_result_url", length = 1000)
    private String jambResultUrl;

    @Column(name = "primary_school_result_url", length = 1000)
    private String primarySchoolResultUrl;

    @Column(name = "waec_result_url", length = 1000)
    private String waecResultUrl;

    @Column(name = "neco_result_url", length = 1000)
    private String necoResultUrl;

    @ManyToOne
    @JoinColumn(name = "program_id", nullable = false)
    private Program programmeApplied;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false)
    private UserEntity user;
}
