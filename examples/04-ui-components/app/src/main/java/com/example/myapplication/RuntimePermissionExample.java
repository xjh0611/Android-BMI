package com.example.myapplication;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

/** Demonstrates CAMERA permission only. It does not take photographs. */
public class RuntimePermissionExample extends AppCompatActivity {
    private static final int REQUEST_CAMERA = 100;
    private TextView status;
    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle(R.string.component_permission_title);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        int pad = (int) (20 * getResources().getDisplayMetrics().density);
        root.setPadding(pad, pad, pad, pad);
        status = new TextView(this);
        root.addView(status);
        TextView explanation = new TextView(this);
        explanation.setText(R.string.component_permission_explanation);
        root.addView(explanation);
        Button request = new Button(this);
        request.setText(R.string.component_permission_request);
        root.addView(request);
        request.setOnClickListener(v -> requestIfNeeded());
        Button settings = new Button(this);
        settings.setText(R.string.component_open_settings);
        root.addView(settings);
        settings.setOnClickListener(v -> startActivity(new Intent(
                Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
                Uri.parse("package:" + getPackageName()))));
        setContentView(root);
        refreshStatus();
    }
    @Override protected void onResume() {
        super.onResume();
        if (status != null) refreshStatus();
    }
    private boolean granted() {
        return ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                == PackageManager.PERMISSION_GRANTED;
    }
    private void refreshStatus() {
        status.setText(granted() ? R.string.component_permission_granted
                : R.string.component_permission_not_granted);
    }
    private void requestIfNeeded() {
        if (granted()) { refreshStatus(); return; }
        if (ActivityCompat.shouldShowRequestPermissionRationale(this, Manifest.permission.CAMERA)) {
            new AlertDialog.Builder(this)
                    .setTitle(R.string.component_permission_title)
                    .setMessage(R.string.component_permission_rationale)
                    .setNegativeButton(android.R.string.cancel, null)
                    .setPositiveButton(android.R.string.ok, (dialog, which) -> requestCamera())
                    .show();
        } else {
            requestCamera();
        }
    }
    private void requestCamera() {
        ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.CAMERA}, REQUEST_CAMERA);
    }
    @Override public void onRequestPermissionsResult(int requestCode,
            @NonNull String[] permissions, @NonNull int[] results) {
        super.onRequestPermissionsResult(requestCode, permissions, results);
        if (requestCode == REQUEST_CAMERA) {
            boolean ok = results.length > 0 && results[0] == PackageManager.PERMISSION_GRANTED;
            status.setText(ok ? R.string.component_permission_granted : R.string.component_permission_denied);
        }
    }
}
