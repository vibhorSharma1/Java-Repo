package org.example;

import org.json.JSONArray;
import org.json.JSONObject;

public class YouTubeAPIHandler {

    public static void main(String[] args) {
        String jsonResponse = "{...}";  // Your provided JSON response here

        // Parse the JSON response
        JSONObject jsonObject = new JSONObject(jsonResponse);
        JSONArray items = jsonObject.getJSONArray("items");

        for (int i = 0; i < items.length(); i++) {
            JSONObject item = items.getJSONObject(i);
            JSONObject snippet = item.getJSONObject("snippet");

            String videoTitle = snippet.getString("title");
            String channelName = snippet.getString("channelTitle");
            String videoId = item.getString("id");
            String publishDate = snippet.getString("publishedAt");

            System.out.println("Video Title: " + videoTitle);
            System.out.println("Channel Name: " + channelName);
            System.out.println("Video ID: " + videoId);
            System.out.println("Publish Date: " + publishDate);

            // Assume the like count is part of statistics
            if (item.has("statistics")) {
                JSONObject statistics = item.getJSONObject("statistics");
                int likeCount = statistics.getInt("likeCount");
                System.out.println("Like Count: " + likeCount);
            } else {
                System.out.println("Like Count: Not available");
            }
        }
    }
}
