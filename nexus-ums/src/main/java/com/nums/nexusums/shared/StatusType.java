package com.nums.nexusums.shared;

public enum StatusType {
    ACTIVE("Active"),
    INACTIVE("Inactive"),
    ARCHIVED("Archived");

    private final String label;
    StatusType(String label) {
        this.label = label;
    }

    public String getStatusLabel() {
        return this.label;
    }
}
