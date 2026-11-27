package com.example.myapplication;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.myapplication.history.BmiRecord;
import com.example.myapplication.history.BmiTrendChartView;
import com.example.myapplication.history.HistoryViewModel;

import java.util.List;
import java.util.Locale;

public class HistoryActivity extends AppCompatActivity {

    private BmiTrendChartView chartView;
    private TextView statusText;
    private TextView demoNotice;
    private TextView recordsText;
    private Button demoButton;
    private HistoryViewModel viewModel;

    @Override
    protected void attachBaseContext(android.content.Context newBase) {
        super.attachBaseContext(LocaleHelper.wrap(newBase));
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);
        setTitle(R.string.history_title);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        chartView = findViewById(R.id.bmiTrendChart);
        statusText = findViewById(R.id.historyStatus);
        demoNotice = findViewById(R.id.historyDemoNotice);
        recordsText = findViewById(R.id.historyRecords);
        demoButton = findViewById(R.id.addDemoRecordsButton);

        viewModel = new ViewModelProvider(this).get(HistoryViewModel.class);

        viewModel.getRecords().observe(this, this::renderRecords);

        viewModel.getDemoInsertCount().observe(this, count -> {
            if (count != null) {
                viewModel.consumeDemoCount();
                Toast.makeText(
                        this,
                        getString(R.string.history_demo_inserted, count),
                        Toast.LENGTH_LONG
                ).show();
            }
        });

        demoButton.setOnClickListener(v -> viewModel.insertDemoRecords());

        viewModel.getError().observe(this, failed -> {
            if (Boolean.TRUE.equals(failed)) {
                viewModel.consumeError();
                Toast.makeText(this, R.string.history_load_error, Toast.LENGTH_LONG).show();
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        viewModel.loadRecords();
    }

    private void renderRecords(List<BmiRecord> records) {
        if (records == null) return;

        chartView.setRecords(records);
        statusText.setText(getString(R.string.history_records_count, records.size()));

        boolean hasDemo = false;
        StringBuilder text = new StringBuilder();

        for (int i = records.size() - 1; i >= 0; i--) {
            BmiRecord record = records.get(i);
            if (record.demo) hasDemo = true;

            text.append(getString(
                    R.string.history_record_line,
                    record.date,
                    record.bmi
            ));

            if (record.demo) {
                text.append("  ").append(getString(R.string.history_demo_tag));
            }
            text.append('\n');
        }

        demoNotice.setVisibility(hasDemo ? android.view.View.VISIBLE : android.view.View.GONE);
        recordsText.setText(text.length() == 0
                ? getString(R.string.history_empty)
                : text.toString());
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
