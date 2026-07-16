package com.nums.nexusums.user.types;

public enum StaffDesignation {
    GRADUATE_ASSISTANT("Graduate Assistant", "GA"),
    ASSISTANT_LECTURER("Assistant Lecturer", "AL"),
    LECTURER_II("Lecturer II", "LECII"),
    LECTURER_I("Lecturer I", "LECI"),
    SENIOR_LECTURER("Senior Lecturer", "SL"),
    ASSOCIATE_PROFESSOR("Associate Professor", "AP"),
    PROFESSOR("Professor", "PROF");

    private final String displayName;
    private final String shortCode;

    StaffDesignation(String displayName, String shortCode) {
        this.displayName = displayName;
        this.shortCode = shortCode;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public String getShortCode() {
        return this.shortCode;
    }
}
