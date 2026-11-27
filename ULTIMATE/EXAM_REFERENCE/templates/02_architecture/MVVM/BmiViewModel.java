package com.example.bmi.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.bmi.model.BmiCalculator;

public class BmiViewModel extends ViewModel {

    // Represents the state of the BMI report screen
    public static class BmiUiState {

        public final BmiCalculator.Result result;
        public final String error;

        private BmiUiState(
                BmiCalculator.Result result,
                String error
        ) {
            this.result = result;
            this.error = error;
        }

        public static BmiUiState success(
                BmiCalculator.Result result
        ) {
            return new BmiUiState(result, null);
        }

        public static BmiUiState failure(
                String error
        ) {
            return new BmiUiState(null, error);
        }
    }

    // Model: performs BMI calculation and classification
    private final BmiCalculator calculator =
            new BmiCalculator();

    // Observable UI state
    private final MutableLiveData<BmiUiState> state =
            new MutableLiveData<>();

    public LiveData<BmiUiState> getState() {
        return state;
    }

    // Called when the View requests a BMI calculation
    public void calculateBMI(
            int age,
            boolean male,
            double heightCm,
            double weightKg
    ) {
        try {
            BmiCalculator.Result result =
                    calculator.calculate(
                            age,
                            male,
                            heightCm,
                            weightKg
                    );

            state.setValue(
                    BmiUiState.success(result)
            );

        } catch (IllegalArgumentException e) {

            state.setValue(
                    BmiUiState.failure(e.getMessage())
            );
        }
    }
}
