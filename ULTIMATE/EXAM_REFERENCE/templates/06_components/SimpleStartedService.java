package com.example.bmi.exam;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

public class SimpleStartedService extends Service {

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        String task = intent == null ? "default" : intent.getStringExtra("task");

        // Demonstration only. Real long work should use an appropriate
        // background-work API and must respect modern Android restrictions.
        new Thread(() -> {
            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } finally {
                stopSelf(startId);
            }
        }).start();

        return START_NOT_STICKY;
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null; // Started Service, not a bound Service.
    }
}
