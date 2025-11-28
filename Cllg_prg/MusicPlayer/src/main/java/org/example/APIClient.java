package org.example;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import org.json.JSONArray;
import org.json.JSONObject;
import java.util.ArrayList;
import java.util.List;

public class APIClient {
    private static final String API_URL = "https://itunes.apple.com/search?term=arijit+sing&limit=10";

    public List<Song> fetchSongs() {
        List<Song> songs = new ArrayList<>();
        try {
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder(URI.create(API_URL)).build();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            JSONObject obj = new JSONObject(response.body());
            JSONArray results = obj.getJSONArray("results");

            for (int i = 0; i < results.length(); i++) {
                JSONObject songJson = results.getJSONObject(i);
                Song song = new Song(
                        songJson.getString("trackName"),
                        songJson.getString("artistName"),
                        songJson.getString("previewUrl"),
                        songJson.getString("artworkUrl100")
                );
                songs.add(song);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return songs;
    }
}
