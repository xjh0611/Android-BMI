package com.example.bmi;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.text.DecimalFormat;

public class ReportActivity extends AppCompatActivity {

    private final double[][] BOYS = {

            {12.8, 13.1, 18.8, 21.4},
            {13.0, 13.3, 19.8, 23.0},
            {13.2, 13.6, 20.9, 24.6},
            {13.5, 13.8, 21.8, 26.0},
            {13.8, 14.1, 22.7, 27.3},
            {14.1, 14.5, 23.6, 28.3},
            {14.4, 14.8, 24.3, 29.2},
            {14.7, 15.1, 25.0, 30.0},
            {15.0, 15.4, 25.5, 30.6},
            {15.3, 15.8, 26.1, 31.2},
            {15.6, 16.1, 26.5, 31.7},
            {15.9, 16.3, 27.0, 32.1},
            {16.1, 16.6, 27.4, 32.4}
    };

    private final double[][] GIRLS = {

            {12.6, 12.8, 18.3, 20.5},
            {12.8, 13.1, 19.1, 21.8},
            {13.1, 13.4, 20.1, 23.1},
            {13.4, 13.7, 21.0, 24.4},
            {13.7, 14.1, 21.9, 25.6},
            {14.1, 14.4, 22.7, 26.6},
            {14.4, 14.8, 23.4, 27.5},
            {14.8, 15.2, 24.0, 28.3},
            {15.1, 15.5, 24.6, 28.9},
            {15.4, 15.8, 25.0, 29.4},
            {15.7, 16.1, 25.4, 29.7},
            {15.9, 16.3, 25.7, 30.0},
            {16.1, 16.5, 25.9, 30.3}
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_report);

        Bundle bundle = getIntent().getExtras();

        String ageString = bundle.getString("age");
        String gender = bundle.getString("gender");
        String heightString = bundle.getString("height");
        String weightString = bundle.getString("weight");

        int age = Integer.parseInt(ageString);

        double height = Double.parseDouble(heightString) / 100.0;
        double weight = Double.parseDouble(weightString);

        double bmi = weight / (height * height);

        // Use one decimal place for chart classification
        double chartBmi = Math.round(bmi * 10.0) / 10.0;

        DecimalFormat format = new DecimalFormat("0.00");

        ImageView image = findViewById(R.id.report_image);
        TextView information = findViewById(R.id.report_information);
        TextView result = findViewById(R.id.report_result);
        TextView advice = findViewById(R.id.report_advice);
        TextView warning = findViewById(R.id.report_warning);

        information.setText(
                "Age: " + age + "\nGender: " + gender
        );

        result.setText(
                "Your BMI value is " + format.format(bmi)
        );

        // -------------------------
        // Adult: age > 18
        // -------------------------

        if (age > 18) {

            warning.setVisibility(TextView.GONE);

            if (bmi < 18.5) {

                image.setImageResource(R.drawable.bot_thin);
                advice.setText(R.string.advice_light);

            } else if (bmi < 23.0) {

                image.setImageResource(R.drawable.bot_fit);
                advice.setText(R.string.advice_average);

            } else if (bmi < 25.0) {

                image.setImageResource(R.drawable.bot_fat);
                advice.setText(R.string.advice_heavy);

            } else {

                image.setImageResource(R.drawable.bot_fat);
                advice.setText(R.string.advice_obese);
            }

        }

        // -------------------------
        // Child: age 6 - 18
        // -------------------------

        else {

            double[][] chart;

            if (gender.equals("Male")) {
                chart = BOYS;
            } else {
                chart = GIRLS;
            }

            int index = age - 6;

            double severeUnderMax = chart[index][0];
            double underMax = chart[index][1];
            double acceptableMax = chart[index][2];
            double overweightMax = chart[index][3];

            if (chartBmi <= severeUnderMax) {

                image.setImageResource(R.drawable.bot_thin);
                advice.setText(R.string.advice_light);

                warning.setVisibility(TextView.VISIBLE);
                warning.setText(
                        R.string.warning_severe_underweight
                );

                warning.setTextColor(Color.WHITE);
                warning.setBackgroundColor(
                        Color.rgb(198, 40, 40)
                );

            } else if (chartBmi <= underMax) {

                image.setImageResource(R.drawable.bot_thin);
                advice.setText(R.string.advice_light);

                warning.setVisibility(TextView.GONE);

            } else if (chartBmi <= acceptableMax) {

                image.setImageResource(R.drawable.bot_fit);
                advice.setText(R.string.advice_average);

                warning.setVisibility(TextView.GONE);

            } else if (chartBmi <= overweightMax) {

                image.setImageResource(R.drawable.bot_fat);
                advice.setText(R.string.advice_heavy);

                warning.setVisibility(TextView.GONE);

            } else {

                image.setImageResource(R.drawable.bot_fat);
                advice.setText(R.string.advice_heavy);

                warning.setVisibility(TextView.VISIBLE);
                warning.setText(
                        R.string.warning_severe_overweight
                );

                warning.setTextColor(Color.WHITE);
                warning.setBackgroundColor(
                        Color.rgb(198, 40, 40)
                );
            }
        }
    }
}