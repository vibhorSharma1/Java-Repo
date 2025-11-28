package org.example;

import javazoom.jl.decoder.JavaLayerException;
import javazoom.jl.player.advanced.AdvancedPlayer;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;

public class MusicPlayer {
    private AdvancedPlayer player;
    private List<Song> songList;
    private int currentIndex;
    private Thread playerThread;
    private Timeline progressTimeline;
    private int playbackPosition;
    private int songDuration;  // Song duration in milliseconds

    public MusicPlayer(List<Song> songList) {
        this.songList = songList;
        this.currentIndex = 0;
    }

    public void play() {
        if (player != null) {
            player.close();
        }

        // Ensure the playerThread is not running before creating a new one
        if (playerThread != null && playerThread.isAlive()) {
            playerThread.interrupt();
        }

        playerThread = new Thread(() -> {
            try {
                String url = songList.get(currentIndex).getPreviewUrl();
                System.out.println("Playing URL: " + url); // Debugging info

                // Save location for the downloaded song
                File saveLocation = new File("downloaded_song.mp3");
                System.out.println("Saving to: " + saveLocation.getAbsolutePath());

                // Download the song and show progress
                URL songUrl = new URL(url);
                URLConnection connection = songUrl.openConnection();
                int totalSize = connection.getContentLength();
                try (InputStream input = connection.getInputStream();
                     FileOutputStream output = new FileOutputStream(saveLocation)) {
                    byte[] buffer = new byte[1024];
                    int bytesRead;
                    int downloadedSize = 0;
                    while ((bytesRead = input.read(buffer)) != -1) {
                        output.write(buffer, 0, bytesRead);
                        downloadedSize += bytesRead;
                        int progress = (int) ((downloadedSize / (double) totalSize) * 100);
                        System.out.println("Download progress: " + progress + "%");
                    }
                }

                // Verify the downloaded file size
                System.out.println("Downloaded file size: " + saveLocation.length() + " bytes");

                // Check if the file exists and is readable
                if (saveLocation.exists() && saveLocation.canRead()) {
                    // Play the downloaded file
                    try (InputStream fileInput = new FileInputStream(saveLocation)) {
                        System.out.println("Playing the downloaded file...");
                        player = new AdvancedPlayer(fileInput);

                        // Start a timeline to estimate playback progress
                        playbackPosition = 0;
                        songDuration = getSongDuration(url);
                        startProgressTimeline();

                        player.play();
                        System.out.println("Playback completed.");
                    }
                } else {
                    System.out.println("File not readable or does not exist.");
                }

            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                stopProgressTimeline();
            }
        });
        playerThread.start();
    }

    private int getSongDuration(String url) {
        // Approximate the duration of the song if not available directly
        // As we are using previewUrl, we can assume it is around 30 seconds for most previews.
        return 30 * 1000; // 30 seconds in milliseconds
    }

    public void stop() {
        if (player != null) {
            player.close();
        }

        // Interrupt the player thread
        if (playerThread != null && playerThread.isAlive()) {
            playerThread.interrupt();
        }

        stopProgressTimeline();
    }

    private void startProgressTimeline() {
        progressTimeline = new Timeline(new KeyFrame(Duration.seconds(1), e -> {
            playbackPosition += 1000; // Increment by 1 second
            int progress = (int) ((playbackPosition / (double) songDuration) * 100);
            System.out.println("Playback progress: " + progress + "%");
        }));
        progressTimeline.setCycleCount(Timeline.INDEFINITE);
        progressTimeline.play();
    }

    private void stopProgressTimeline() {
        if (progressTimeline != null) {
            progressTimeline.stop();
        }
    }

    public void next() {
        if (currentIndex < songList.size() - 1) {
            currentIndex++;
            play();
        }
    }

    public void previous() {
        if (currentIndex > 0) {
            currentIndex--;
            play();
        }
    }

    public Song getCurrentSong() {
        if (songList != null && !songList.isEmpty()) {
            return songList.get(currentIndex);
        }
        return null;
    }
}
