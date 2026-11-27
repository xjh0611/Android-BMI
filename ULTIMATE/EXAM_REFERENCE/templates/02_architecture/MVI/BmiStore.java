
package com.example.bmi.mvi;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.bmi.model.BmiCalculator;

public class BmiStore extends ViewModel {

    private final BmiCalculator calculator =
            new BmiCalculator();

    private final MutableLiveData<BmiState> state =
            new MutableLiveData<>(BmiState.idle());

    public LiveData<BmiState> getState() {
        return state;
    }

    public void dispatch(BmiIntent intent) {

        if (intent instanceof BmiIntent.Calculate) {

            BmiIntent.Calculate action =
                    (BmiIntent.Calculate) intent;

            try {
                BmiCalculator.Result result =
                        calculator.calculate(
                                action.age,
                                action.male,
                                action.heightCm,
                                action.weightKg
                        );

                state.setValue(
                        BmiState.success(result)
                );

            } catch (IllegalArgumentException e) {

                state.setValue(
                        BmiState.error(e.getMessage())
                );
            }
        }
    }
}
