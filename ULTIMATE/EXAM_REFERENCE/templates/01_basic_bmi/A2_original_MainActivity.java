package com.example.bmi;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText ageET;
    EditText heightET;
    EditText weightET;

    Spinner genderSpinner;
    Button submitButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        ageET = findViewById(R.id.ageET);
        heightET = findViewById(R.id.heightET);
        weightET = findViewById(R.id.weightET);

        genderSpinner = findViewById(R.id.genderSpinner);
        submitButton = findViewById(R.id.reportBtn);

        submitButton.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {

                String age = ageET.getText().toString().trim();
                String height = heightET.getText().toString().trim();
                String weight = weightET.getText().toString().trim();

                String gender =
                        genderSpinner.getSelectedItem().toString();

                // Check empty input
                if (age.isEmpty()
                        || height.isEmpty()
                        || weight.isEmpty()) {

                    Toast.makeText(
                            MainActivity.this,
                            R.string.bmi_warning,
                            Toast.LENGTH_LONG
                    ).show();

                    return;
                }

                int ageValue;

                try {
                    ageValue = Integer.parseInt(age);
                } catch (NumberFormatException e) {

                    Toast.makeText(
                            MainActivity.this,
                            R.string.bmi_warning,
                            Toast.LENGTH_LONG
                    ).show();

                    return;
                }

                // Child chart only covers ages 6 to 18
                if (ageValue < 6) {

                    Toast.makeText(
                            MainActivity.this,
                            R.string.age_warning,
                            Toast.LENGTH_LONG
                    ).show();

                    return;
                }

                // Create Intent
                Intent intent = new Intent(
                        MainActivity.this,
                        ReportActivity.class
                );

                // Put all information into Bundle
                Bundle bundle = new Bundle();

                bundle.putString("age", age);
                bundle.putString("gender", gender);
                bundle.putString("height", height);
                bundle.putString("weight", weight);

                intent.putExtras(bundle);

                startActivity(intent);
            }
        });
    }
}