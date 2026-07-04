package com.nums.nexusums.user.mapper;

import com.nums.nexusums.user.dto.response.StudentSummaryResponse;
import com.nums.nexusums.user.model.Student;
import org.springframework.stereotype.Component;

@Component
public class StudentMapper {
    public StudentSummaryResponse toStudentSummary(Student student) {
        return StudentSummaryResponse.builder()
                .studentId(student.getId())
                .matricNo(student.getMatricNo())
                .currentLevel(student.getCurrentLevel().name())
                .expelled(student.isExpelled())
                .fullName(student.getUser().getFullName())
                .departmentName(student.getDepartment().getName())
                .build();
    }
}
