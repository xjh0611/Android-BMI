package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.myapplication.model.BmiCalculator;
import java.util.Locale;

public class ReportActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_report);
        setTitle(R.string.report_title);
        findViewById(R.id.backButton).setOnClickListener(v -> finish());

        Intent input = getIntent();
        int age = input.getIntExtra("age", -1);
        double height = input.getDoubleExtra("height", Double.NaN);
        double weight = input.getDoubleExtra("weight", Double.NaN);
        String gender = input.getStringExtra("gender");
        if (!("Male".equals(gender) || "Female".equals(gender))) {
            showError();
            return;
        }
        boolean male = "Male".equals(gender);
        try {
            BmiCalculator.Result result = new BmiCalculator().calculate(age, male, height, weight);
            TextView information = findViewById(R.id.report_information);
            TextView bmiView = findViewById(R.id.report_result);
            TextView advice = findViewById(R.id.report_advice);
            TextView warning = findViewById(R.id.report_warning);
            information.setText(getString(R.string.report_age, age) + "\n"
                    + getString(R.string.report_gender,
                    getString(male ? R.string.gender_male : R.string.gender_female)));
            bmiView.setText(getString(R.string.report_bmi,
                    String.format(Locale.US, "%.2f", result.bmi)));
            switch (result.category) {
                case UNDERWEIGHT: advice.setText(R.string.advice_light); break;
                case NORMAL: advice.setText(R.string.advice_average); break;
                case OVERWEIGHT: advice.setText(R.string.advice_heavy); break;
                case OBESE: advice.setText(R.string.advice_obese); break;
            }
            if (result.severeUnderweight || result.severeOverweight) {
                warning.setVisibility(View.VISIBLE);
                warning.setText(result.severeUnderweight
                        ? R.string.warning_severe_underweight : R.string.warning_severe_overweight);
            } else {
                warning.setVisibility(View.GONE);
            }
        } catch (IllegalArgumentException e) {
            showError();
        }
    }

    private void showError() {
        Toast.makeText(this, R.string.bmi_warning, Toast.LENGTH_LONG).show();
        finish();
    }
}
