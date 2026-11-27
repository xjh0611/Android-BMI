package com.example.myapplication;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/** Explicitly started by a visible Activity, performs one short job, then stops. */
public class SimpleStartedService extends Service {
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean destroyed;

    @Override public int onStartCommand(Intent intent, int flags, int startId) {
        executor.execute(() -> {
            try {
                long sum = 0;
                for (int i = 1; i <= 100000; i++) {
                    if (Thread.currentThread().isInterrupted()) return;
                    sum += i;
                }
                if (!destroyed) {
                    String result = "1 + ... + 100000 = " + sum;
                    getSharedPreferences("component_demo_state", MODE_PRIVATE).edit()
                            .putString("last_service_result", result).apply();
                    Intent message = new Intent(this, SimpleBroadcastReceiver.class);
                    message.putExtra("message", result);
                    sendBroadcast(message);
                }
            } finally {
                // Earlier queued starts cannot stop a later startId.
                if (!destroyed) stopSelf(startId);
            }
        });
        return START_NOT_STICKY;
    }
    @Override public IBinder onBind(Intent intent) { return null; }
    @Override public void onDestroy() {
        destroyed = true;
        executor.shutdownNow();
        super.onDestroy();
    }
}
