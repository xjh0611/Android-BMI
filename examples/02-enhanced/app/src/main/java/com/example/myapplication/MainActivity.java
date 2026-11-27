package com.example.myapplication;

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

import androidx.lifecycle.ViewModelProvider;
import com.example.myapplication.model.BmiCalculator;
import com.example.myapplication.viewmodel.MeasurementViewModel;
import com.example.myapplication.storage.UserPreferencesRepository;
import com.example.myapplication.storage.UserPreferencesRepository.UserProfile;

public class MainActivity extends AppCompatActivity {

    private EditText ageET;
    private EditText heightET;
    private EditText weightET;
    private Spinner genderSpinner;
    private Button submitButton;
    private Button viewHistoryButton;

    private UserPreferencesRepository preferencesRepository;
    private MeasurementViewModel measurementViewModel;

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

        measurementViewModel = new ViewModelProvider(this).get(MeasurementViewModel.class);
        measurementViewModel.getState().observe(this, state -> {
            if (state == null) return;
            boolean ready = state.status != MeasurementViewModel.Status.SAVING;
            submitButton.setEnabled(ready);
            viewHistoryButton.setEnabled(ready);
            ageET.setEnabled(ready);
            heightET.setEnabled(ready);
            weightET.setEnabled(ready);
            genderSpinner.setEnabled(ready);
            if (state.status == MeasurementViewModel.Status.SUCCESS) {
                measurementViewModel.markHandled();
                Intent intent = new Intent(this, ReportActivity.class);
                intent.putExtra("age", state.age);
                intent.putExtra("gender", state.male ? "Male" : "Female");
                intent.putExtra("height", state.heightCm);
                intent.putExtra("weight", state.weightKg);
                startActivity(intent);
            } else if (state.status == MeasurementViewModel.Status.ERROR) {
                measurementViewModel.markHandled();
                Toast.makeText(this, R.string.storage_error, Toast.LENGTH_LONG).show();
            }
        });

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

        try {
            // Reject even extremely large/small finite inputs that produce a non-finite BMI.
            new BmiCalculator().calculate(ageValue, "Male".equals(gender), heightValue, weightValue);
        } catch (IllegalArgumentException e) {
            showInputWarning();
            return;
        }
        // Save once on this explicit action; ViewModel keeps work across rotation.
        measurementViewModel.save(ageValue, "Male".equals(gender), heightValue, weightValue);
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
