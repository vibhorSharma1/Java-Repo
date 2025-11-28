package org.example;

import org.json.JSONArray;
import org.json.JSONObject;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class APIClient {
    private static final String API_KEY = "AIzaSyAYnpjs8f2kj-J2jPI4xF4DLu9vFFSHHYI"; // Replace with your actual API key
    private static final String API_URL = "https://youtube.googleapis.com/youtube/v3/videos?part=snippet%2CcontentDetails%2Cstatistics&chart=mostPopular&maxWidth=20&regionCode=IN&key=" + API_KEY;

    public void fetchVideoDetails() {
        try {
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(API_URL))
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            parseResponse(response.body());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void parseResponse(String responseBody) {
        JSONObject jsonObject = new JSONObject(responseBody);
        JSONArray items = jsonObject.getJSONArray("items");

        for (int i = 0; i < items.length(); i++) {
            JSONObject item = items.getJSONObject(i);
            JSONObject snippet = item.getJSONObject("snippet");
            JSONObject statistics = item.getJSONObject("statistics");

            String videoTitle = snippet.getString("title");
            String channelName = snippet.getString("channelTitle");
            String videoId = item.getString("id");
            String publishDate = snippet.getString("publishedAt");
            int likeCount = statistics.getInt("likeCount");

            System.out.println("Video Title: " + videoTitle);
            System.out.println("Channel Name: " + channelName);
            System.out.println("Video ID: " + videoId);
            System.out.println("Publish Date: " + publishDate);
            System.out.println("Like Count: " + likeCount);
        }
    }

    public static void main(String[] args) {
        APIClient apiClient = new APIClient();
        apiClient.fetchVideoDetails();
    }
}
