package com.moodsync.controllers;

import com.moodsync.models.Mood;
import com.moodsync.models.Song;
import com.moodsync.models.UserSession;
import com.moodsync.services.PlaylistService;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.TilePane;
import javafx.scene.layout.VBox;

import java.util.List;

public class DashboardController {

    @FXML private Label userLabel;
    @FXML private Label moodLabel;
    @FXML private Label nowPlayingTitle;
    @FXML private Label nowPlayingArtist;
    @FXML private Label nowPlayingMood;
    @FXML private Button playPauseBtn;
    @FXML private TilePane songGrid;

    private final PlaylistService playlistService = new PlaylistService();
    private boolean isPlaying = false;
    private List<Song> moodPlaylist;
    private int currentSongIndex = 0;

    @FXML
    public void initialize() {
        UserSession session = UserSession.getInstance();
        userLabel.setText(session.getUserEmail().split("@")[0]);
        moodLabel.setText("Mood: " + session.getCurrentMood().getDisplayName());

        moodPlaylist = playlistService.getSongsByMood(session.getCurrentMood());
        loadPlaylist();
        
        if (!moodPlaylist.isEmpty()) {
            updateNowPlaying(moodPlaylist.get(0));
        }
    }

    private void loadPlaylist() {
        songGrid.getChildren().clear();
        for (Song song : moodPlaylist) {
            songGrid.getChildren().add(createSongCard(song));
        }
    }

    private VBox createSongCard(Song song) {
        VBox card = new VBox(10);
        card.getStyleClass().add("song-card");
        card.setPrefWidth(350);
        card.setAlignment(Pos.CENTER_LEFT);

        Label title = new Label(song.getTitle());
        title.setStyle("-fx-font-weight: bold; -fx-font-size: 16px;");
        
        Label artist = new Label(song.getArtist());
        artist.setStyle("-fx-opacity: 0.7;");

        HBox footer = new HBox(10);
        footer.setAlignment(Pos.CENTER_LEFT);
        
        Label moodTag = new Label(song.getMood().getDisplayName());
        moodTag.getStyleClass().add("mood-tag");
        moodTag.setStyle("-fx-font-size: 10px;");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button favBtn = new Button(song.isFavorite() ? "❤️" : "🤍");
        favBtn.getStyleClass().add("icon-button");
        favBtn.setOnAction(e -> {
            song.setFavorite(!song.isFavorite());
            favBtn.setText(song.isFavorite() ? "❤️" : "🤍");
        });

        footer.getChildren().addAll(moodTag, spacer, favBtn);
        card.getChildren().addAll(title, artist, footer);

        card.setOnMouseClicked(e -> {
            updateNowPlaying(song);
            currentSongIndex = moodPlaylist.indexOf(song);
        });

        return card;
    }

    private void updateNowPlaying(Song song) {
        nowPlayingTitle.setText(song.getTitle());
        nowPlayingArtist.setText(song.getArtist());
        nowPlayingMood.setText(song.getMood().getDisplayName());
        isPlaying = true;
        playPauseBtn.setText("⏸");
    }

    @FXML
    private void handlePlayPause() {
        isPlaying = !isPlaying;
        playPauseBtn.setText(isPlaying ? "⏸" : "▶");
    }

    @FXML
    private void handleNext() {
        if (!moodPlaylist.isEmpty()) {
            currentSongIndex = (currentSongIndex + 1) % moodPlaylist.size();
            updateNowPlaying(moodPlaylist.get(currentSongIndex));
        }
    }

    @FXML
    private void handlePrevious() {
        if (!moodPlaylist.isEmpty()) {
            currentSongIndex = (currentSongIndex - 1 + moodPlaylist.size()) % moodPlaylist.size();
            updateNowPlaying(moodPlaylist.get(currentSongIndex));
        }
    }
}
