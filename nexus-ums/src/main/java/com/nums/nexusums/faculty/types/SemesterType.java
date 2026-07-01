package com.nums.nexusums.faculty.types;

public enum SemesterType {
    FIRST_SEMESTER("First Semester"),
    SECOND_SEMESTER("Second Semester");

    private final String semester;
    SemesterType(String semester) {
        this.semester = semester;
    }

    public String getDisplaySemester() {
        return this.semester;
    }
}
