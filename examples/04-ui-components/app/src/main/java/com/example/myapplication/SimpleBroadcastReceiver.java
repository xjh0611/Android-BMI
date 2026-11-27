package com.example.myapplication;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.widget.Toast;

/** Manifest receiver; explicit app-internal intents only, exported=false. */
public class SimpleBroadcastReceiver extends BroadcastReceiver {
    @Override public void onReceive(Context context, Intent intent) {
        if (intent == null) return;
        String message = intent.getStringExtra("message");
        if (message == null) message = "(empty)";
        context.getSharedPreferences("component_demo_state", Context.MODE_PRIVATE)
                .edit().putString("last_broadcast", message).apply();
        Log.d("ComponentsDemo", "Received: " + message);
        Toast.makeText(context, context.getString(R.string.component_receiver_result, message),
                Toast.LENGTH_SHORT).show();
        // Return quickly; no HTTP call or long computation inside onReceive.
    }
}
