
package com.example.bmi;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private EditText ageET;
    private EditText heightET;
    private EditText weightET;

    private Spinner genderSpinner;
    private Button submitButton;

    // ----------------------------------
    // Activity initialization
    // ----------------------------------

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        ageET = findViewById(R.id.ageET);
        heightET = findViewById(R.id.heightET);
        weightET = findViewById(R.id.weightET);

        genderSpinner = findViewById(R.id.genderSpinner);
        submitButton = findViewById(R.id.reportBtn);

        // Restore data after screen rotation
        if (savedInstanceState != null) {
            ageET.setText(
                    savedInstanceState.getString("saved_age", "")
            );

            heightET.setText(
                    savedInstanceState.getString("saved_height", "")
            );

            weightET.setText(
                    savedInstanceState.getString("saved_weight", "")
            );

            genderSpinner.setSelection(
                    savedInstanceState.getInt("saved_gender", 0)
            );
        }

        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openReport();
            }
        });
    }

    // ----------------------------------
    // Save data when Activity is recreated
    // ----------------------------------

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);

        outState.putString(
                "saved_age",
                ageET.getText().toString()
        );

        outState.putString(
                "saved_height",
                heightET.getText().toString()
        );

        outState.putString(
                "saved_weight",
                weightET.getText().toString()
        );

        outState.putInt(
                "saved_gender",
                genderSpinner.getSelectedItemPosition()
        );
    }

    // ----------------------------------
    // BMI input validation and navigation
    // ----------------------------------

    private void openReport() {

        String age = ageET.getText().toString().trim();
        String height = heightET.getText().toString().trim();
        String weight = weightET.getText().toString().trim();

        // Keep gender identifiers independent of UI language
        String gender =
                genderSpinner.getSelectedItemPosition() == 0
                        ? "Male"
                        : "Female";

        // Check empty input
        if (age.isEmpty() ||
                height.isEmpty() ||
                weight.isEmpty()) {

            showInputWarning();
            return;
        }

        int ageValue;
        double heightValue;
        double weightValue;

        try {
            ageValue = Integer.parseInt(age);
            heightValue = Double.parseDouble(height);
            weightValue = Double.parseDouble(weight);

        } catch (NumberFormatException e) {
            showInputWarning();
            return;
        }

        // Child BMI chart covers ages 6 to 18
        if (ageValue < 6) {
            Toast.makeText(
                    this,
                    R.string.age_warning,
                    Toast.LENGTH_LONG
            ).show();
            return;
        }

        // Reject invalid or non-finite values
        if (ageValue > 120 ||
                !Double.isFinite(heightValue) ||
                !Double.isFinite(weightValue) ||
                heightValue <= 0 ||
                weightValue <= 0) {

            showInputWarning();
            return;
        }

        // Launch ReportActivity
        Intent intent = new Intent(
                MainActivity.this,
                ReportActivity.class
        );

        Bundle bundle = new Bundle();

        bundle.putString("age", age);
        bundle.putString("gender", gender);
        bundle.putString("height", height);
        bundle.putString("weight", weight);

        intent.putExtras(bundle);

        startActivity(intent);
    }

    private void showInputWarning() {
        Toast.makeText(
                this,
                R.string.bmi_warning,
                Toast.LENGTH_LONG
        ).show();
    }

    // ----------------------------------
    // Options Menu
    // ----------------------------------

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(
                R.menu.options_menu,
                menu
        );
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(
            @NonNull MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.menu_english) {
            changeLanguage("en");
            return true;
        }

        if (id == R.id.menu_chinese) {
            changeLanguage("zh");
            return true;
        }

        if (id == R.id.menu_about) {
            new AlertDialog.Builder(this)
                    .setTitle(R.string.menu_about)
                    .setMessage(R.string.about_message)
                    .setPositiveButton(
                            android.R.string.ok,
                            null
                    )
                    .show();

            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    // ----------------------------------
    // Language switching
    // ----------------------------------

    @SuppressWarnings("deprecation")
    private void changeLanguage(String languageCode) {

        Locale locale = new Locale(languageCode);
        Locale.setDefault(locale);

        Configuration config = new Configuration(
                getResources().getConfiguration()
        );

        config.setLocale(locale);

        getResources().updateConfiguration(
                config,
                getResources().getDisplayMetrics()
        );

        // Recreate Activity to reload translated resources
        // Current form values are saved by onSaveInstanceState()
        recreate();
    }
}
