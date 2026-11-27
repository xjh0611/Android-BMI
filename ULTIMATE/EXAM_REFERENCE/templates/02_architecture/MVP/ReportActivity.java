
package com.example.bmi;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.bmi.model.BmiCalculator;
import com.example.bmi.presenter.BmiPresenter;

import java.text.DecimalFormat;

public class ReportActivity extends AppCompatActivity
        implements BmiPresenter.View {

    private ImageView reportImage;
    private TextView reportInformation;
    private TextView bmiResultView;
    private TextView reportAdvice;
    private TextView reportWarning;

    private BmiPresenter presenter;

    private int age;
    private boolean male;
    private double heightCm;
    private double weightKg;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_report);

        reportImage = findViewById(R.id.report_image);
        reportInformation = findViewById(R.id.report_information);
        bmiResultView = findViewById(R.id.report_result);
        reportAdvice = findViewById(R.id.report_advice);
        reportWarning = findViewById(R.id.report_warning);

        // Register the result TextView for the context menu.
        registerForContextMenu(bmiResultView);
        bmiResultView.setLongClickable(true);

        // Get the values passed from MainActivity.
        Bundle bundle = getIntent().getExtras();

        if (bundle == null) {
            finish();
            return;
        }

        try {
            String ageText = bundle.getString("age");
            String genderText = bundle.getString("gender");
            String heightText = bundle.getString("height");
            String weightText = bundle.getString("weight");

            age = Integer.parseInt(ageText);
            male = "Male".equals(genderText);
            heightCm = Double.parseDouble(heightText);
            weightKg = Double.parseDouble(weightText);

        } catch (Exception e) {
            showError("Invalid input data");
            return;
        }

        presenter = new BmiPresenter(this);

        // Delegate BMI calculation to Presenter.
        presenter.calculateBMI(age, male, heightCm, weightKg);
    }

    // -----------------------------------------
    // MVP View: render the BMI calculation result
    // -----------------------------------------

    @Override
    public void showResult(BmiCalculator.Result result) {

        String genderText = getString(
                male ? R.string.gender_male : R.string.gender_female
        );

        reportInformation.setText(
                getString(R.string.report_age, age)
                        + "\n"
                        + getString(R.string.report_gender, genderText)
        );

        DecimalFormat format = new DecimalFormat("0.00");

        bmiResultView.setText(
                getString(R.string.report_bmi, format.format(result.bmi))
        );

        // Hide warnings unless the result is severe.
        reportWarning.setVisibility(View.GONE);

        // Display the illustration and advice.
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
    }

    private void showSevereWarning(int messageResId) {
        reportWarning.setVisibility(View.VISIBLE);
        reportWarning.setText(messageResId);
        reportWarning.setTextColor(Color.WHITE);
        reportWarning.setBackgroundColor(
                Color.rgb(198, 40, 40)
        );
    }

    @Override
    public void showError(String message) {
        Toast.makeText(
                this,
                message,
                Toast.LENGTH_LONG
        ).show();

        finish();
    }

    // -----------------------------------------
    // Context Menu
    // -----------------------------------------

    @Override
    public void onCreateContextMenu(
            ContextMenu menu,
            View v,
            ContextMenu.ContextMenuInfo menuInfo) {

        super.onCreateContextMenu(menu, v, menuInfo);

        if (v.getId() == R.id.report_result) {
            getMenuInflater().inflate(R.menu.context_menu, menu);
        }
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.context_copy) {
            copyBMI();
            return true;
        }

        if (id == R.id.context_share) {
            shareBMI();
            return true;
        }

        return super.onContextItemSelected(item);
    }

    private void copyBMI() {

        String bmiText = bmiResultView.getText().toString();

        ClipboardManager clipboard =
                (ClipboardManager) getSystemService(
                        Context.CLIPBOARD_SERVICE
                );

        if (clipboard != null) {
            ClipData clip = ClipData.newPlainText(
                    "BMI",
                    bmiText
            );

            clipboard.setPrimaryClip(clip);

            Toast.makeText(
                    this,
                    R.string.copy_success,
                    Toast.LENGTH_SHORT
            ).show();
        }
    }

    private void shareBMI() {

        String bmiText = bmiResultView.getText().toString();

        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, bmiText);

        startActivity(
                Intent.createChooser(shareIntent, null)
        );
    }
}
