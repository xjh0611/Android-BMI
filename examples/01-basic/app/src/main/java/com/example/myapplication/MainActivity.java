package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.myapplication.model.BmiCalculator;

public class MainActivity extends AppCompatActivity {
    private EditText ageET;
    private EditText heightET;
    private EditText weightET;
    private Spinner genderSpinner;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        ageET = findViewById(R.id.ageET);
        heightET = findViewById(R.id.heightET);
        weightET = findViewById(R.id.weightET);
        genderSpinner = findViewById(R.id.genderSpinner);
        findViewById(R.id.reportBtn).setOnClickListener(v -> openReport());
    }

    private void openReport() {
        String ageText = ageET.getText().toString().trim();
        String heightText = heightET.getText().toString().trim();
        String weightText = weightET.getText().toString().trim();
        if (ageText.isEmpty() || heightText.isEmpty() || weightText.isEmpty()) {
            showWarning();
            return;
        }
        try {
            int age = Integer.parseInt(ageText);
            double height = Double.parseDouble(heightText);
            double weight = Double.parseDouble(weightText);
            boolean male = genderSpinner.getSelectedItemPosition() == 0;
            // Validate with the same model that the report uses.
            new BmiCalculator().calculate(age, male, height, weight);

            Intent intent = new Intent(this, ReportActivity.class);
            intent.putExtra("age", age);                 // int
            intent.putExtra("gender", male ? "Male" : "Female"); // String
            intent.putExtra("height", height);           // double, cm
            intent.putExtra("weight", weight);           // double, kg
            startActivity(intent);
        } catch (IllegalArgumentException e) {
            // NumberFormatException is already a subclass of IllegalArgumentException.
            showWarning();
        }
    }

    private void showWarning() {
        Toast.makeText(this, R.string.bmi_warning, Toast.LENGTH_LONG).show();
    }
}
