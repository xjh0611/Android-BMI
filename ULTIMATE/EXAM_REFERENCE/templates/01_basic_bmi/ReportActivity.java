package com.example.bmi;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.bmi.model.BmiCalculator;

import java.text.DecimalFormat;

public class ReportActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_report);

        Bundle data = getIntent().getExtras();
        if (data == null) {
            finish();
            return;
        }

        int age = data.getInt("age", -1);
        String gender = data.getString("gender", "Male");
        double height = data.getDouble("height", 0);
        double weight = data.getDouble("weight", 0);

        ImageView image = findViewById(R.id.report_image);
        TextView information = findViewById(R.id.report_information);
        TextView resultView = findViewById(R.id.report_result);
        TextView advice = findViewById(R.id.report_advice);
        TextView warning = findViewById(R.id.report_warning);

        try {
            BmiCalculator calculator = new BmiCalculator();
            BmiCalculator.Result result =
                    calculator.calculate(age, "Male".equals(gender), height, weight);

            information.setText(getString(R.string.report_information, age,
                    getString("Male".equals(gender)
                            ? R.string.gender_male : R.string.gender_female)));

            resultView.setText(getString(R.string.report_bmi,
                    new DecimalFormat("0.00").format(result.bmi)));

            warning.setVisibility(TextView.GONE);

            switch (result.category) {
                case UNDERWEIGHT:
                    image.setImageResource(R.drawable.bot_thin);
                    advice.setText(R.string.advice_light);
                    break;
                case NORMAL:
                    image.setImageResource(R.drawable.bot_fit);
                    advice.setText(R.string.advice_average);
                    break;
                case OVERWEIGHT:
                    image.setImageResource(R.drawable.bot_fat);
                    advice.setText(R.string.advice_heavy);
                    break;
                case OBESE:
                    image.setImageResource(R.drawable.bot_fat);
                    advice.setText(R.string.advice_obese);
                    break;
            }

            if (result.severeUnderweight) {
                warning.setVisibility(TextView.VISIBLE);
                warning.setText(R.string.warning_severe_underweight);
            } else if (result.severeOverweight) {
                warning.setVisibility(TextView.VISIBLE);
                warning.setText(R.string.warning_severe_overweight);
            }

            if (result.severeUnderweight || result.severeOverweight) {
                warning.setTextColor(Color.WHITE);
                warning.setBackgroundColor(Color.rgb(198, 40, 40));
            }

        } catch (IllegalArgumentException e) {
            Toast.makeText(this, R.string.invalid_range, Toast.LENGTH_LONG).show();
            finish();
        }
    }
}
