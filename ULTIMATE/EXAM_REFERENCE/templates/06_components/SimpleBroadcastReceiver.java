package com.example.bmi.exam;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;

public class SimpleBroadcastReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        if (intent == null) return;

        String message = intent.getStringExtra("message");
        Log.d("SimpleReceiver", "Received: " + message);
    }
}
