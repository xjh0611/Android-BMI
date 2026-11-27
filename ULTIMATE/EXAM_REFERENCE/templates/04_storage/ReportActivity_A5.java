package com.example.bmi;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.InputType;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.bmi.history.BmiHistoryRepository;
import com.example.bmi.model.BmiCalculator;
import com.example.bmi.viewmodel.BmiViewModel;

import java.text.DecimalFormat;

public class ReportActivity extends AppCompatActivity {

    private ImageView reportImage;
    private TextView reportInformation;
    private TextView bmiResultView;
    private TextView reportAdvice;
    private TextView reportWarning;
    private TextView aiAdvice;
    private Button generateAdviceButton;
    private Button viewHistoryButton;

    private BmiViewModel viewModel;
    private BmiHistoryRepository historyRepository;

    private int age;
    private boolean male;
    private double heightCm;
    private double weightKg;

    @Override
    protected void attachBaseContext(Context newBase) {
        super.attachBaseContext(LocaleHelper.wrap(newBase));
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_report);
        setTitle(R.string.app_name);

        reportImage = findViewById(R.id.report_image);
        reportInformation = findViewById(R.id.report_information);
        bmiResultView = findViewById(R.id.report_result);
        reportAdvice = findViewById(R.id.report_advice);
        reportWarning = findViewById(R.id.report_warning);
        aiAdvice = findViewById(R.id.ai_advice);
        generateAdviceButton = findViewById(R.id.ai_generate_button);
        viewHistoryButton = findViewById(R.id.viewHistoryButton);

        registerForContextMenu(bmiResultView);
        bmiResultView.setLongClickable(true);

        Bundle data = getIntent().getExtras();
        if (data == null) {
            showError();
            return;
        }

        try {
            age = Integer.parseInt(data.getString("age"));
            male = "Male".equals(data.getString("gender"));
            heightCm = Double.parseDouble(data.getString("height"));
            weightKg = Double.parseDouble(data.getString("weight"));
        } catch (Exception e) {
            showError();
            return;
        }

        historyRepository = new BmiHistoryRepository(this);

        viewModel = new ViewModelProvider(this).get(BmiViewModel.class);

        viewModel.getState().observe(this, state -> {
            if (state == null) return;
            if (state.error != null) {
                showError();
            } else if (state.result != null) {
                showResult(state.result);
            }
        });

        viewModel.getAiState().observe(this, this::renderAiState);

        generateAdviceButton.setOnClickListener(v -> askForApiKey());

        viewHistoryButton.setOnClickListener(v ->
                startActivity(new Intent(this, HistoryActivity.class)));

        if (viewModel.getState().getValue() == null) {
            viewModel.calculateBMI(age, male, heightCm, weightKg);
        }
    }

    private void showResult(BmiCalculator.Result result) {
        String genderText = getString(
                male ? R.string.gender_male : R.string.gender_female
        );

        reportInformation.setText(
                getString(R.string.report_age, age)
                        + "\n"
                        + getString(R.string.report_gender, genderText)
        );

        DecimalFormat formatter = new DecimalFormat("0.00");
        bmiResultView.setText(
                getString(R.string.report_bmi, formatter.format(result.bmi))
        );

        reportWarning.setVisibility(View.GONE);

        switch (result.category) {
            case UNDERWEIGHT:
                reportImage.setImageResource(R.drawable.bot_thin);
                reportAdvice.setText(R.string.advice_light);
                break;
            case NORMAL:
                reportImage.setImageResource(R.drawable.bot_fit);
                reportAdvice.setText(R.string.advice_average);
                break;
            case OVERWEIGHT:
                reportImage.setImageResource(R.drawable.bot_fat);
                reportAdvice.setText(R.string.advice_heavy);
                break;
            case OBESE:
                reportImage.setImageResource(R.drawable.bot_fat);
                reportAdvice.setText(R.string.advice_obese);
                break;
        }

        if (result.severeUnderweight) {
            showSevereWarning(R.string.warning_severe_underweight);
        } else if (result.severeOverweight) {
            showSevereWarning(R.string.warning_severe_overweight);
        }

        // Save the latest BMI result for today.
        // The date is the primary key, so another calculation today replaces it.
        historyRepository.saveTodayRecord(
                age,
                male ? "Male" : "Female",
                heightCm,
                weightKg,
                result.bmi
        );
    }

    private void showSevereWarning(int messageId) {
        reportWarning.setVisibility(View.VISIBLE);
        reportWarning.setText(messageId);
        reportWarning.setTextColor(Color.WHITE);
        reportWarning.setBackgroundColor(Color.rgb(198, 40, 40));
    }

    // Keep Assignment 04 AI feature, but never hard-code the API key.
    private void askForApiKey() {
        EditText input = new EditText(this);
        input.setSingleLine(true);
        input.setInputType(
                InputType.TYPE_CLASS_TEXT
                        | InputType.TYPE_TEXT_VARIATION_PASSWORD
        );
        input.setHint(R.string.ai_key_hint);

        new AlertDialog.Builder(this)
                .setTitle(R.string.ai_key_title)
                .setMessage(R.string.ai_key_description)
                .setView(input)
                .setNegativeButton(android.R.string.cancel, null)
                .setPositiveButton(R.string.ai_generate, (dialog, which) -> {
                    String key = input.getText().toString().trim();
                    if (key.isEmpty()) {
                        Toast.makeText(
                                this,
                                R.string.ai_key_required,
                                Toast.LENGTH_SHORT
                        ).show();
                        return;
                    }
                    viewModel.generateAdvice(
                            key,
                            age,
                            male,
                            LocaleHelper.getLanguage(this)
                    );
                })
                .show();
    }

    private void renderAiState(BmiViewModel.AiUiState state) {
        if (state == null) return;

        generateAdviceButton.setEnabled(
                state.status != BmiViewModel.AiStatus.LOADING
        );

        switch (state.status) {
            case IDLE:
                aiAdvice.setText(R.string.ai_initial);
                break;
            case LOADING:
                aiAdvice.setText(R.string.ai_loading);
                break;
            case SUCCESS:
                aiAdvice.setText(state.message);
                break;
            case ERROR:
                aiAdvice.setText(getString(R.string.ai_failed, state.message));
                break;
        }
    }

    private void showError() {
        Toast.makeText(this, R.string.bmi_warning, Toast.LENGTH_LONG).show();
        finish();
    }

    @Override
    public void onCreateContextMenu(
            ContextMenu menu, View v, ContextMenu.ContextMenuInfo info) {
        super.onCreateContextMenu(menu, v, info);
        if (v.getId() == R.id.report_result) {
            getMenuInflater().inflate(R.menu.context_menu, menu);
        }
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.context_copy) {
            copyBMI();
            return true;
        }
        if (item.getItemId() == R.id.context_share) {
            shareBMI();
            return true;
        }
        return super.onContextItemSelected(item);
    }

    private void copyBMI() {
        ClipboardManager clipboard =
                (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        if (clipboard != null) {
            clipboard.setPrimaryClip(
                    ClipData.newPlainText("BMI", bmiResultView.getText())
            );
            Toast.makeText(this, R.string.copy_success, Toast.LENGTH_SHORT).show();
        }
    }

    private void shareBMI() {
        Intent share = new Intent(Intent.ACTION_SEND);
        share.setType("text/plain");
        share.putExtra(Intent.EXTRA_TEXT, bmiResultView.getText().toString());
        startActivity(Intent.createChooser(share, null));
    }

    @Override
    protected void onDestroy() {
        if (historyRepository != null) {
            historyRepository.close();
        }
        super.onDestroy();
    }
}
