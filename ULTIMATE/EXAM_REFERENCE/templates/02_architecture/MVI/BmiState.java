
package com.example.bmi.mvi;

import com.example.bmi.model.BmiCalculator;

public final class BmiState {

    public enum Status {
        IDLE,
        SUCCESS,
        ERROR
    }

    public final Status status;
    public final BmiCalculator.Result result;
    public final String error;

    private BmiState(
            Status status,
            BmiCalculator.Result result,
            String error
    ) {
        this.status = status;
        this.result = result;
        this.error = error;
    }

    public static BmiState idle() {
        return new BmiState(
                Status.IDLE,
                null,
                null
        );
    }

    public static BmiState success(
            BmiCalculator.Result result
    ) {
        return new BmiState(
                Status.SUCCESS,
                result,
                null
        );
    }

    public static BmiState error(String message) {
        return new BmiState(
                Status.ERROR,
                null,
                message
        );
    }
}
