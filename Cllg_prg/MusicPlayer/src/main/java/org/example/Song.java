package org.example;

public class Song {
    private String trackName;
    private String artistName;
    private String previewUrl;
    private String artworkUrl;

    public Song(String trackName, String artistName, String previewUrl, String artworkUrl) {
        this.trackName = trackName;
        this.artistName = artistName;
        this.previewUrl = previewUrl;
        this.artworkUrl = artworkUrl;
    }

    public String getTrackName() {
        return trackName;
    }

    public String getArtistName() {
        return artistName;
    }

    public String getPreviewUrl() {
        return previewUrl;
    }

    public String getArtworkUrl() {
        return artworkUrl;
    }
}
