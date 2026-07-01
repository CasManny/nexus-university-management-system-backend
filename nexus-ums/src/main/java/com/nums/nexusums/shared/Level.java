package com.nums.nexusums.shared;

public enum Level {
    LEVEL_100(100),
    LEVEL_200(200),
    LEVEL_300(300),
    LEVEL_400(400),
    LEVEL_500(500);

    private final int value;

    Level(int value) {
        this.value = value;
    }

    public int getValue() {
        return this.value;
    }
}
