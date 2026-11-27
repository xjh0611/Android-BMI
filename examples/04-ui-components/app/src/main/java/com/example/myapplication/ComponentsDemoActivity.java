package com.example.myapplication;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

/** Optional entry screen: insert a single button in your existing MainActivity to open it. */
public class ComponentsDemoActivity extends AppCompatActivity {
    private TextView status;
    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle(R.string.component_hub_title);
        ScrollView scroll = new ScrollView(this);
        LinearLayout content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        int pad = (int) (20 * getResources().getDisplayMetrics().density);
        content.setPadding(pad, pad, pad, pad);
        scroll.addView(content);
        addButton(content, R.string.component_open_recycler,
                () -> startActivity(new Intent(this, RecyclerDemoActivity.class)));
        addButton(content, R.string.component_open_fragment,
                () -> startActivity(new Intent(this, FragmentDemoActivity.class)));
        addButton(content, R.string.component_open_permission,
                () -> startActivity(new Intent(this, RuntimePermissionExample.class)));
        addButton(content, R.string.component_start_service, () -> {
            startService(new Intent(this, SimpleStartedService.class));
            status.setText(R.string.component_service_started);
        });
        addButton(content, R.string.component_send_broadcast, () -> {
            Intent message = new Intent(this, SimpleBroadcastReceiver.class);
            message.putExtra("message", "Hello from ComponentsDemoActivity");
            sendBroadcast(message);
            status.setText(R.string.component_broadcast_sent);
        });
        addButton(content, R.string.component_refresh, this::refresh);
        status = new TextView(this);
        content.addView(status);
        addButton(content, R.string.component_back, this::finish);
        setContentView(scroll);
        refresh();
    }
    private void addButton(LinearLayout content, int label, Runnable action) {
        Button button = new Button(this);
        button.setText(label);
        button.setOnClickListener(v -> action.run());
        content.addView(button, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));
    }
    @Override protected void onResume() {
        super.onResume();
        if (status != null) refresh();
    }
    private void refresh() {
        SharedPreferences state = getSharedPreferences("component_demo_state", MODE_PRIVATE);
        status.setText(getString(R.string.component_status,
                state.getString("last_service_result", getString(R.string.component_none)),
                state.getString("last_broadcast", getString(R.string.component_none))));
    }
}
