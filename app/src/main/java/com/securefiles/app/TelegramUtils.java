package com.securefiles.app;

import android.util.Log;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;

public class TelegramUtils {
    private static final String TAG = "TelegramUtils";

    public static void sendMessage(String botToken, String chatId, String message) {
        new Thread(() -> {
            try {
                String urlStr = "https://api.telegram.org/bot" + botToken + "/sendMessage?chat_id=" + chatId + "&text=" + URLEncoder.encode(message, "UTF-8");
                URL url = new URL(urlStr);
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("GET");
                conn.connect();
                
                int response = conn.getResponseCode();
                Log.d(TAG, "Response: " + response);
                
            } catch (Exception e) {
                Log.e(TAG, "Error sending msg", e);
            }
        }).start();
    }
}
