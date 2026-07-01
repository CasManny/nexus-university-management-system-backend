package com.nums.nexusums.faculty.types;

import lombok.Getter;

@Getter
public enum DegreeType {

    // Undergraduate
    BA("Bachelor of Arts", 4),
    BSC("Bachelor of Science", 4),
    BENG("Bachelor of Engineering", 5),
    BTECH("Bachelor of Technology", 5),
    LLB("Bachelor of Laws", 5),

    // Postgraduate
    MA("Master of Arts", 2),
    MSC("Master of Science", 2),
    MBA("Master of Business Administration", 2),
    LLM("Master of Laws", 1),

    // Doctoral
    PHD("Doctor of Philosophy", 4),
    MD("Doctor of Medicine", 6);

    private final String label;
    private final int duration;

    DegreeType(String label, int duration) {
        this.label = label;
        this.duration = duration;
    }

    public String getDegreeLabel() {
        return this.label;
    }
}