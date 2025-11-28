import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import javazoom.jl.player.advanced.AdvancedPlayer;
import org.json.JSONArray;
import org.json.JSONObject;

public class MusicPlayer extends JFrame implements ActionListener {
    private static final String API_URL = "https://itunes.apple.com/search?term=arijit+singh&limit=2";
    private JButton playButton, pauseButton, stopButton, nextButton, previousButton;
    private JLabel songNameLabel;
    private JProgressBar progressBar;
    private JList<String> playlist;
    private DefaultListModel<String> playlistModel;
    private AdvancedPlayer player;
    private boolean isPlaying = false;
    private boolean isPaused = false;
    private List<String> songUrls;
    private int currentSongIndex = 0;

    public MusicPlayer() {
        setTitle("Arijit Singh Music Player");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Create components
        playButton = new JButton("Play");
        pauseButton = new JButton("Pause");
        stopButton = new JButton("Stop");
        nextButton = new JButton("Next");
        previousButton = new JButton("Previous");
        songNameLabel = new JLabel("No song playing", SwingConstants.CENTER);
        progressBar = new JProgressBar();
        playlistModel = new DefaultListModel<>();
        playlist = new JList<>(playlistModel);
        songUrls = new ArrayList<>();

        // Add action listeners
        playButton.addActionListener(this);
        pauseButton.addActionListener(this);
        stopButton.addActionListener(this);
        nextButton.addActionListener(this);
        previousButton.addActionListener(this);

        // Create panel and add components
        JPanel controlPanel = new JPanel();
        controlPanel.setLayout(new GridLayout(1, 5));
        controlPanel.add(previousButton);
        controlPanel.add(playButton);
        controlPanel.add(pauseButton);
        controlPanel.add(stopButton);
        controlPanel.add(nextButton);

        // Create main panel
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.add(songNameLabel, BorderLayout.NORTH);
        mainPanel.add(new JScrollPane(playlist), BorderLayout.CENTER);
        mainPanel.add(controlPanel, BorderLayout.SOUTH);
        mainPanel.add(progressBar, BorderLayout.NORTH);

        // Add panel to frame
        add(mainPanel);

        setVisible(true);

        // Fetch songs from API
        fetchSongsFromAPI();
    }

    private void fetchSongsFromAPI() {
        try {
            URL url = new URL(API_URL);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");

            BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            reader.close();

            JSONObject jsonResponse = new JSONObject(response.toString());
            JSONArray results = jsonResponse.getJSONArray("results");

            for (int i = 0; i < results.length(); i++) {
                JSONObject song = results.getJSONObject(i);
                String trackName = song.getString("trackName");
                String previewUrl = song.getString("previewUrl");
                playlistModel.addElement(trackName);
                songUrls.add(previewUrl);
            }

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error fetching songs from API", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == playButton) {
            playMusic();
        } else if (e.getSource() == pauseButton) {
            pauseMusic();
        } else if (e.getSource() == stopButton) {
            stopMusic();
        } else if (e.getSource() == nextButton) {
            playNextSong();
        } else if (e.getSource() == previousButton) {
            playPreviousSong();
        }
    }

    private void playMusic() {
        if (!songUrls.isEmpty()) {
            try {
                if (!isPlaying && !isPaused) {
                    new Thread(() -> {
                        try {
                            URL url = new URL(songUrls.get(currentSongIndex));
                            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                            InputStream inputStream = new BufferedInputStream(connection.getInputStream());
                            player = new AdvancedPlayer(inputStream);
                            isPlaying = true;
                            songNameLabel.setText(playlistModel.getElementAt(currentSongIndex));
                            player.play();
                            if (player == null) {
                                playNextSong();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }).start();
                } else if (isPaused) {
                    // For simplicity, we'll just restart the song when unpausing
                    new Thread(() -> {
                        try {
                            URL url = new URL(songUrls.get(currentSongIndex));
                            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                            InputStream inputStream = new BufferedInputStream(connection.getInputStream());
                            player = new AdvancedPlayer(inputStream);
                            isPlaying = true;
                            isPaused = false;
                            player.play();
                            if (player == null) {
                                playNextSong();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }).start();
                }
                updateProgressBar();
            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error playing song", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void pauseMusic() {
        if (player != null && isPlaying) {
            player.close();
            isPaused = true;
            isPlaying = false;
        }
    }

    private void stopMusic() {
        if (player != null) {
            player.close();
            isPlaying = false;
            isPaused = false;
            progressBar.setValue(0);
        }
    }

    private void playNextSong() {
        stopMusic();
        currentSongIndex = (currentSongIndex + 1) % songUrls.size();
        playMusic();
    }

    private void playPreviousSong() {
        stopMusic();
        currentSongIndex = (currentSongIndex - 1 + songUrls.size()) % songUrls.size();
        playMusic();
    }

    private void updateProgressBar() {
        // A placeholder method for the progress bar, as handling it is complex with streaming.
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MusicPlayer::new);
    }
}
