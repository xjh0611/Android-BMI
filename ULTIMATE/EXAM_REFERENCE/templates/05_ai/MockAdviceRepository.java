package com.example.bmi.ai;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

// Use this in a fully offline exam to demonstrate the same async UI flow.
// It does NOT call a real server.
public class MockAdviceRepository {

    public interface Callback {
        void onSuccess(String message);
        void onError(String message);
    }

    private final ExecutorService executor =
            Executors.newSingleThreadExecutor();

    public void requestAdvice(double score, int age,
                              String language, Callback callback) {
        executor.execute(() -> {
            try {
                Thread.sleep(400); // Simulate a short request delay.

                String result;
                if ("zh".equals(language)) {
                    result = "示例建议：当前数值为 " + score
                            + "。请结合个人情况保持均衡饮食和规律活动。";
                } else {
                    result = "Demo advice: your value is " + score
                            + ". Maintain balanced nutrition and regular activity.";
                }

                callback.onSuccess(result);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                callback.onError("Request cancelled");
            }
        });
    }

    public void close() {
        executor.shutdownNow();
    }
}
