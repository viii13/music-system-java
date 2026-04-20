package com.moodsync.models;

public enum Mood {
    HAPPY("Happy"),
    CALM("Calm"),
    SAD("Sad");

    private final String displayName;

    Mood(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
