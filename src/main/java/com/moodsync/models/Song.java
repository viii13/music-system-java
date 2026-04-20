package com.moodsync.models;

public class Song {
    private final String id;
    private final String title;
    private final String artist;
    private final Mood mood;
    private boolean isFavorite;

    public Song(String id, String title, String artist, Mood mood) {
        this.id = id;
        this.title = title;
        this.artist = artist;
        this.mood = mood;
        this.isFavorite = false;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getArtist() { return artist; }
    public Mood getMood() { return mood; }
    public boolean isFavorite() { return isFavorite; }
    public void setFavorite(boolean favorite) { isFavorite = favorite; }
}
