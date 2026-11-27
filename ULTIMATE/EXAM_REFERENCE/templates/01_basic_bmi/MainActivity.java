package com.example.bmi;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText ageET;
    private EditText heightET;
    private EditText weightET;
    private Spinner genderSpinner;
    private Button reportBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ageET = findViewById(R.id.ageET);
        heightET = findViewById(R.id.heightET);
        weightET = findViewById(R.id.weightET);
        genderSpinner = findViewById(R.id.genderSpinner);
        reportBtn = findViewById(R.id.reportBtn);

        reportBtn.setOnClickListener(v -> submit());
    }

    private void submit() {
        String ageText = ageET.getText().toString().trim();
        String heightText = heightET.getText().toString().trim();
        String weightText = weightET.getText().toString().trim();

        if (ageText.isEmpty() || heightText.isEmpty() || weightText.isEmpty()) {
            Toast.makeText(this, R.string.bmi_warning, Toast.LENGTH_LONG).show();
            return;
        }

        final int age;
        final double height;
        final double weight;

        try {
            age = Integer.parseInt(ageText);
            height = Double.parseDouble(heightText);
            weight = Double.parseDouble(weightText);
        } catch (NumberFormatException e) {
            Toast.makeText(this, R.string.invalid_number, Toast.LENGTH_LONG).show();
            return;
        }

        if (age < 6 || age > 120 || !Double.isFinite(height)
                || !Double.isFinite(weight) || height <= 0 || weight <= 0) {
            Toast.makeText(this, R.string.invalid_range, Toast.LENGTH_LONG).show();
            return;
        }

        String gender = genderSpinner.getSelectedItemPosition() == 0
                ? "Male" : "Female";

        Intent intent = new Intent(MainActivity.this, ReportActivity.class);
        intent.putExtra("age", age);
        intent.putExtra("gender", gender);
        intent.putExtra("height", height);
        intent.putExtra("weight", weight);
        startActivity(intent);
    }
}
