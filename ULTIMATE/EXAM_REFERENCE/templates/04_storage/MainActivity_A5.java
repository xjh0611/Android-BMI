package com.example.bmi;

import android.content.Context;
import android.content.Intent;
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

import com.example.bmi.storage.UserPreferencesRepository;
import com.example.bmi.storage.UserPreferencesRepository.UserProfile;

public class MainActivity extends AppCompatActivity {

    private EditText ageET;
    private EditText heightET;
    private EditText weightET;
    private Spinner genderSpinner;
    private Button submitButton;
    private Button viewHistoryButton;

    private UserPreferencesRepository preferencesRepository;

    @Override
    protected void attachBaseContext(Context newBase) {
        super.attachBaseContext(LocaleHelper.wrap(newBase));
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        setTitle(R.string.app_name);

        ageET = findViewById(R.id.ageET);
        heightET = findViewById(R.id.heightET);
        weightET = findViewById(R.id.weightET);
        genderSpinner = findViewById(R.id.genderSpinner);
        submitButton = findViewById(R.id.reportBtn);
        viewHistoryButton = findViewById(R.id.viewHistoryBtn);

        preferencesRepository = new UserPreferencesRepository(this);

        if (savedInstanceState != null) {
            ageET.setText(savedInstanceState.getString("saved_age", ""));
            heightET.setText(savedInstanceState.getString("saved_height", ""));
            weightET.setText(savedInstanceState.getString("saved_weight", ""));
            genderSpinner.setSelection(savedInstanceState.getInt("saved_gender", 0));
        } else {
            // Restore the profile saved during the previous successful calculation.
            UserProfile profile = preferencesRepository.loadProfile();
            if (profile != null) {
                ageET.setText(String.valueOf(profile.age));
                heightET.setText(String.valueOf(profile.heightCm));
                genderSpinner.setSelection(
                        "Female".equals(profile.gender) ? 1 : 0
                );
            }
        }

        submitButton.setOnClickListener(v -> openReport());

        viewHistoryButton.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, HistoryActivity.class)));
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("saved_age", ageET.getText().toString());
        outState.putString("saved_height", heightET.getText().toString());
        outState.putString("saved_weight", weightET.getText().toString());
        outState.putInt("saved_gender", genderSpinner.getSelectedItemPosition());
    }

    private void openReport() {
        String age = ageET.getText().toString().trim();
        String height = heightET.getText().toString().trim();
        String weight = weightET.getText().toString().trim();

        String gender = genderSpinner.getSelectedItemPosition() == 0
                ? "Male" : "Female";

        if (age.isEmpty() || height.isEmpty() || weight.isEmpty()) {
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

        if (ageValue < 6) {
            Toast.makeText(this, R.string.age_warning, Toast.LENGTH_LONG).show();
            return;
        }

        if (ageValue > 120
                || !Double.isFinite(heightValue)
                || !Double.isFinite(weightValue)
                || heightValue <= 0
                || weightValue <= 0) {
            showInputWarning();
            return;
        }

        // SharedPreferences remembers only the slowly changing profile fields.
        preferencesRepository.saveProfile(
                ageValue, gender, (float) heightValue
        );

        Intent intent = new Intent(MainActivity.this, ReportActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("age", age);
        bundle.putString("gender", gender);
        bundle.putString("height", height);
        bundle.putString("weight", weight);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    private void showInputWarning() {
        Toast.makeText(this, R.string.bmi_warning, Toast.LENGTH_LONG).show();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.options_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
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
                    .setPositiveButton(android.R.string.ok, null)
                    .show();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    private void changeLanguage(String languageCode) {
        LocaleHelper.setLanguage(this, languageCode);
        recreate();
    }
}
