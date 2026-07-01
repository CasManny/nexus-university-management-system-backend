package com.nums.nexusums.user.types;

public enum GenderType {
    F("Female"),
    M("Male");
    private final String gender;
    GenderType(String gender) {
        this.gender = gender;
    }

    public String getGender() {
        return this.gender;
    }
}
