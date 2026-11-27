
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
import androidx.lifecycle.ViewModelProvider;

import com.example.bmi.model.BmiCalculator;
import com.example.bmi.mvi.BmiIntent;
import com.example.bmi.mvi.BmiState;
import com.example.bmi.mvi.BmiStore;

import java.text.DecimalFormat;

public class ReportActivity extends AppCompatActivity {

    private ImageView reportImage;
    private TextView reportInformation;
    private TextView bmiResultView;
    private TextView reportAdvice;
    private TextView reportWarning;

    private BmiStore store;

    private int age;
    private boolean male;
    private double heightCm;
    private double weightKg;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_report);

        // Initialize UI
        reportImage = findViewById(R.id.report_image);
        reportInformation = findViewById(R.id.report_information);
        bmiResultView = findViewById(R.id.report_result);
        reportAdvice = findViewById(R.id.report_advice);
        reportWarning = findViewById(R.id.report_warning);

        // Enable Context Menu
        registerForContextMenu(bmiResultView);
        bmiResultView.setLongClickable(true);

        // Receive input data
        Bundle bundle = getIntent().getExtras();

        if (bundle == null) {
            showError();
            return;
        }

        try {
            age = Integer.parseInt(
                    bundle.getString("age")
            );

            male = "Male".equals(
                    bundle.getString("gender")
            );

            heightCm = Double.parseDouble(
                    bundle.getString("height")
            );

            weightKg = Double.parseDouble(
                    bundle.getString("weight")
            );

        } catch (Exception e) {
            showError();
            return;
        }

        // Obtain the MVI Store
        store = new ViewModelProvider(this)
                .get(BmiStore.class);

        // Observe state and render UI
        store.getState().observe(
                this,
                this::render
        );

        // Dispatch calculation when no result exists
        BmiState currentState =
                store.getState().getValue();

        if (currentState == null ||
                currentState.status == BmiState.Status.IDLE) {

            store.dispatch(
                    new BmiIntent.Calculate(
                            age,
                            male,
                            heightCm,
                            weightKg
                    )
            );
        }
    }

    // ----------------------------------
    // MVI render function
    // ----------------------------------

    private void render(BmiState state) {

        if (state == null) {
            return;
        }

        if (state.status == BmiState.Status.ERROR) {
            showError();
            return;
        }

        if (state.status == BmiState.Status.SUCCESS &&
                state.result != null) {

            showResult(state.result);
        }
    }

    // ----------------------------------
    // Display BMI result
    // ----------------------------------

    private void showResult(BmiCalculator.Result result) {

        String localizedGender = getString(
                male
                        ? R.string.gender_male
                        : R.string.gender_female
        );

        reportInformation.setText(
                getString(R.string.report_age, age)
                        + "\n"
                        + getString(
                        R.string.report_gender,
                        localizedGender
                )
        );

        DecimalFormat formatter =
                new DecimalFormat("0.00");

        bmiResultView.setText(
                getString(
                        R.string.report_bmi,
                        formatter.format(result.bmi)
                )
        );

        // Reset warnings
        reportWarning.setVisibility(View.GONE);

        switch (result.category) {

            case UNDERWEIGHT:
                reportImage.setImageResource(
                        R.drawable.bot_thin
                );
                reportAdvice.setText(
                        R.string.advice_light
                );
                break;

            case NORMAL:
                reportImage.setImageResource(
                        R.drawable.bot_fit
                );
                reportAdvice.setText(
                        R.string.advice_average
                );
                break;

            case OVERWEIGHT:
                reportImage.setImageResource(
                        R.drawable.bot_fat
                );
                reportAdvice.setText(
                        R.string.advice_heavy
                );
                break;

            case OBESE:
                reportImage.setImageResource(
                        R.drawable.bot_fat
                );
                reportAdvice.setText(
                        R.string.advice_obese
                );
                break;
        }

        if (result.severeUnderweight) {
            showSevereWarning(
                    R.string.warning_severe_underweight
            );

        } else if (result.severeOverweight) {
            showSevereWarning(
                    R.string.warning_severe_overweight
            );
        }
    }

    private void showSevereWarning(int messageId) {

        reportWarning.setVisibility(View.VISIBLE);
        reportWarning.setText(messageId);
        reportWarning.setTextColor(Color.WHITE);
        reportWarning.setBackgroundColor(
                Color.rgb(198, 40, 40)
        );
    }

    private void showError() {

        Toast.makeText(
                this,
                R.string.bmi_warning,
                Toast.LENGTH_LONG
        ).show();

        finish();
    }

    // ----------------------------------
    // Context Menu
    // ----------------------------------

    @Override
    public void onCreateContextMenu(
            ContextMenu menu,
            View v,
            ContextMenu.ContextMenuInfo menuInfo
    ) {
        super.onCreateContextMenu(
                menu,
                v,
                menuInfo
        );

        if (v.getId() == R.id.report_result) {
            getMenuInflater().inflate(
                    R.menu.context_menu,
                    menu
            );
        }
    }

    @Override
    public boolean onContextItemSelected(
            @NonNull MenuItem item
    ) {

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

        ClipboardManager clipboard =
                (ClipboardManager) getSystemService(
                        Context.CLIPBOARD_SERVICE
                );

        if (clipboard != null) {

            ClipData clip = ClipData.newPlainText(
                    "BMI",
                    bmiResultView.getText().toString()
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

        Intent shareIntent =
                new Intent(Intent.ACTION_SEND);

        shareIntent.setType("text/plain");

        shareIntent.putExtra(
                Intent.EXTRA_TEXT,
                bmiResultView.getText().toString()
        );

        startActivity(
                Intent.createChooser(
                        shareIntent,
                        null
                )
        );
    }
}
