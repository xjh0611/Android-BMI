package com.example.myapplication.ai;

import android.os.Handler;
import android.os.Looper;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class AiRepository {
    // Beijing Pay-As-You-Go API endpoint. A key for another region needs its matching URL.
    // Singapore: https://dashscope-intl.aliyuncs.com/compatible-mode/v1/chat/completions
    private static final String API_URL =
            "https://dashscope.aliyuncs.com/compatible-mode/v1/chat/completions";
    private static final String MODEL_NAME = "qwen-plus";

    public interface Callback {
        void onSuccess(String suggestion);
        void onError(String errorMessage);
    }

    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    private volatile boolean closed;
    private volatile HttpURLConnection activeConnection;

    public void requestAdvice(String apiKey, double bmi, int age, boolean male,
                              String language, Callback callback) {
        if (closed) return;
        executor.execute(() -> {
            if (closed) return;
            HttpURLConnection connection = null;
            try {
                JSONObject payload = new JSONObject();
                payload.put("model", MODEL_NAME);
                payload.put("temperature", 0.3);
                payload.put("max_tokens", 250);

                boolean chinese = "zh".equals(language);
                String systemPrompt = chinese
                        ? "你是健康科普助手。请严格使用简体中文，结合BMI、年龄和性别给出2至4句通用健康生活建议。"
                          + "不得作疾病诊断，不要提出极端减肥方案。提醒BMI不能单独衡量健康。不要臆测未提供的信息。"
                        : "You are a wellness education assistant. Reply only in English, in 2 to 4 concise sentences. "
                          + "Give general suggestions from BMI, age, and gender. Do not diagnose or recommend extreme diets. "
                          + "Mention that BMI alone does not determine health. Do not infer missing facts.";
                String userPrompt = String.format(Locale.US,
                        "Age: %d; Gender: %s; BMI: %.2f. Give practical, age-appropriate general wellness suggestions.",
                        age, male ? "Male" : "Female", bmi);

                JSONArray messages = new JSONArray();
                messages.put(new JSONObject().put("role", "system").put("content", systemPrompt));
                messages.put(new JSONObject().put("role", "user").put("content", userPrompt));
                payload.put("messages", messages);

                connection = (HttpURLConnection) new URL(API_URL).openConnection();
                activeConnection = connection;
                if (closed) return;
                connection.setRequestMethod("POST");
                connection.setConnectTimeout(15000);
                connection.setReadTimeout(30000);
                connection.setRequestProperty("Authorization", "Bearer " + apiKey);
                connection.setRequestProperty("Content-Type", "application/json; charset=utf-8");
                connection.setDoOutput(true);
                try (OutputStream out = connection.getOutputStream()) {
                    out.write(payload.toString().getBytes(StandardCharsets.UTF_8));
                }

                int status = connection.getResponseCode();
                InputStream stream = status >= 200 && status < 300
                        ? connection.getInputStream() : connection.getErrorStream();
                String body = readAll(stream);
                if (status < 200 || status >= 300) {
                    // Do not display server response: it can contain sensitive request information.
                    String msg = "HTTP " + status + " (check API key, region, model and quota)";
                    mainHandler.post(() -> { if (!closed) callback.onError(msg); });
                    return;
                }

                JSONObject response = new JSONObject(body);
                String advice = response.getJSONArray("choices")
                        .getJSONObject(0).getJSONObject("message")
                        .getString("content").trim();
                if (advice.isEmpty()) throw new IOException("Empty AI response");
                mainHandler.post(() -> { if (!closed) callback.onSuccess(advice); });

            } catch (IOException | JSONException e) {
                String message = "Network or response error: " + e.getClass().getSimpleName();
                mainHandler.post(() -> { if (!closed) callback.onError(message); });
            } finally {
                if (connection != null) connection.disconnect();
                activeConnection = null;
            }
        });
    }

    private static String readAll(InputStream stream) throws IOException {
        if (stream == null) return "";
        StringBuilder result = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(stream, StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) result.append(line);
        }
        return result.toString();
    }

    public void close() {
        closed = true;
        HttpURLConnection connection = activeConnection;
        if (connection != null) connection.disconnect();
        mainHandler.removeCallbacksAndMessages(null);
        executor.shutdownNow();
    }
}
