package com.moodsync.services;

import com.moodsync.models.Mood;
import com.moodsync.models.Song;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class PlaylistService {
    private final List<Song> allSongs = new ArrayList<>();

    public PlaylistService() {
        // Mock data
        allSongs.add(new Song("1", "Walking on Sunshine", "Katrina & The Waves", Mood.HAPPY));
        allSongs.add(new Song("2", "Pharrell Williams", "Happy", Mood.HAPPY));
        allSongs.add(new Song("3", "Good Vibrations", "The Beach Boys", Mood.HAPPY));
        allSongs.add(new Song("4", "Uptown Funk", "Mark Ronson", Mood.HAPPY));

        allSongs.add(new Song("5", "Weightless", "Marconi Union", Mood.CALM));
        allSongs.add(new Song("6", "Clair de Lune", "Claude Debussy", Mood.CALM));
        allSongs.add(new Song("7", "Airstream", "Electra", Mood.CALM));
        allSongs.add(new Song("8", "Sunset Lover", "Petit Biscuit", Mood.CALM));

        allSongs.add(new Song("9", "Someone Like You", "Adele", Mood.SAD));
        allSongs.add(new Song("10", "Fix You", "Coldplay", Mood.SAD));
        allSongs.add(new Song("11", "Hurt", "Johnny Cash", Mood.SAD));
        allSongs.add(new Song("12", "Yesterday", "The Beatles", Mood.SAD));
    }

    public List<Song> getSongsByMood(Mood mood) {
        return allSongs.stream()
                .filter(s -> s.getMood() == mood)
                .collect(Collectors.toList());
    }

    public List<Song> getAllSongs() {
        return allSongs;
    }
}
