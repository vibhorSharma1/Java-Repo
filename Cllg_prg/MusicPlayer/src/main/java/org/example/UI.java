package org.example;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;

import java.util.List;

public class UI {
    private MusicPlayer musicPlayer;
    private ProgressBar progressBar;
    private Label songLabel;

    public UI() {
        APIClient apiClient = new APIClient();
        List<Song> songs = apiClient.fetchSongs();
        musicPlayer = new MusicPlayer(songs);
    }

    public BorderPane createContent() {
        BorderPane root = new BorderPane();

        // Background GIF (you can adjust this part)
        String gifURL = "V:\\Programs\\JAVA\\Cllg_prg\\MusicPlayer\\src\\main\\java\\org\\example\\GIF\\musicGif.gif";
        Label background = new Label();
        background.setStyle("-fx-background-image: url('" + gifURL + "'); -fx-background-size: cover;");

        // Song Label
        songLabel = new Label("No Song Playing");
        songLabel.setStyle("-fx-text-fill: white; -fx-font-size: 16;");

        // Progress Bar
        progressBar = new ProgressBar(0);

        // Buttons
        Button playStopButton = new Button("Play");
        Button nextButton = new Button("Next");
        Button prevButton = new Button("Previous");

        playStopButton.setOnAction(e -> {
            if (musicPlayer.getCurrentSong() == null) {
                musicPlayer.play();
                playStopButton.setText("Stop");
            } else {
                musicPlayer.stop();
                playStopButton.setText("Play");
            }
            updateSongLabel();
        });

        nextButton.setOnAction(e -> {
            musicPlayer.next();
            updateSongLabel();
        });

        prevButton.setOnAction(e -> {
            musicPlayer.previous();
            updateSongLabel();
        });

        HBox controls = new HBox(10, prevButton, playStopButton, nextButton);
        controls.setAlignment(Pos.CENTER);

        StackPane stackPane = new StackPane(background, songLabel, progressBar, controls);
        StackPane.setAlignment(songLabel, Pos.TOP_CENTER);
        StackPane.setAlignment(progressBar, Pos.CENTER);
        StackPane.setAlignment(controls, Pos.BOTTOM_CENTER);

        root.setCenter(stackPane);

        return root;
    }

    private void updateSongLabel() {
        Song currentSong = musicPlayer.getCurrentSong();
        if (currentSong != null) {
            songLabel.setText(currentSong.getTrackName() + " by " + currentSong.getArtistName());
        } else {
            songLabel.setText("No Song Playing");
        }
    }
}
