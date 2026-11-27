package com.example.bmi.presenter;

import com.example.bmi.model.BmiCalculator;

public class BmiPresenter {

    public interface View {
        void showResult(BmiCalculator.Result result);
        void showError(String message);
    }

    private final View view;
    private final BmiCalculator calculator;

    public BmiPresenter(View view) {
        this.view = view;
        this.calculator = new BmiCalculator();
    }

    public void calculateBMI(
            int age,
            boolean male,
            double heightCm,
            double weightKg) {

        try {
            BmiCalculator.Result result =
                    calculator.calculate(
                            age, male, heightCm, weightKg);

            view.showResult(result);

        } catch (IllegalArgumentException e) {
            view.showError(e.getMessage());
        }
    }
}
