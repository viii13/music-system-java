package com.moodsync.models;

public class UserSession {
    private static UserSession instance;
    private String userEmail;
    private Mood currentMood;

    private UserSession() {}

    public static UserSession getInstance() {
        if (instance == null) {
            instance = new UserSession();
        }
        return instance;
    }

    public String getUserEmail() { return userEmail; }
    public void setUserEmail(String userEmail) { this.userEmail = userEmail; }
    public Mood getCurrentMood() { return currentMood; }
    public void setCurrentMood(Mood currentMood) { this.currentMood = currentMood; }

    public void clear() {
        userEmail = null;
        currentMood = null;
    }
}
