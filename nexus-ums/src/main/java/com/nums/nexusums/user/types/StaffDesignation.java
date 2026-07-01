package com.nums.nexusums.user.types;

public enum StaffDesignation {
    GRADUATE_ASSISTANT("Graduate Assistant"),
    ASSISTANT_LECTURER("Assistant Lecturer"),
    LECTURER_II("Lecturer II"),
    LECTURER_I("Lecturer I"),
    SENIOR_LECTURER("Senior Lecturer"),
    ASSOCIATE_PROFESSOR("Associate Professor"),
    PROFESSOR("Professor");

    private final String displayName;

    StaffDesignation(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return this.displayName;
    }
}
