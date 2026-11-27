package com.example.bmi.model;

public class BmiCalculator {

    public enum Category {
        UNDERWEIGHT,
        NORMAL,
        OVERWEIGHT,
        OBESE
    }

    public static class Result {
        public final double bmi;
        public final Category category;
        public final boolean severeUnderweight;
        public final boolean severeOverweight;

        public Result(double bmi, Category category,
                      boolean severeUnderweight,
                      boolean severeOverweight) {
            this.bmi = bmi;
            this.category = category;
            this.severeUnderweight = severeUnderweight;
            this.severeOverweight = severeOverweight;
        }
    }

    private static final double[][] BOYS = {
            {12.8,13.1,18.8,21.4},
            {13.0,13.3,19.8,23.0},
            {13.2,13.6,20.9,24.6},
            {13.5,13.8,21.8,26.0},
            {13.8,14.1,22.7,27.3},
            {14.1,14.5,23.6,28.3},
            {14.4,14.8,24.3,29.2},
            {14.7,15.1,25.0,30.0},
            {15.0,15.4,25.5,30.6},
            {15.3,15.8,26.1,31.2},
            {15.6,16.1,26.5,31.7},
            {15.9,16.3,27.0,32.1},
            {16.1,16.6,27.4,32.4}
    };

    private static final double[][] GIRLS = {
            {12.6,12.8,18.3,20.5},
            {12.8,13.1,19.1,21.8},
            {13.1,13.4,20.1,23.1},
            {13.4,13.7,21.0,24.4},
            {13.7,14.1,21.9,25.6},
            {14.1,14.4,22.7,26.6},
            {14.4,14.8,23.4,27.5},
            {14.8,15.2,24.0,28.3},
            {15.1,15.5,24.6,28.9},
            {15.4,15.8,25.0,29.4},
            {15.7,16.1,25.4,29.7},
            {15.9,16.3,25.7,30.0},
            {16.1,16.5,25.9,30.3}
    };

    public Result calculate(
            int age, boolean male,
            double heightCm, double weightKg) {

        if (age < 6 || age > 120 ||
                !Double.isFinite(heightCm) ||
                !Double.isFinite(weightKg) ||
                heightCm <= 0 || weightKg <= 0) {
            throw new IllegalArgumentException("Invalid BMI input");
        }

        double heightM = heightCm / 100.0;
        double bmi = weightKg / (heightM * heightM);

        if (!Double.isFinite(bmi)) {
            throw new IllegalArgumentException("Invalid BMI result");
        }

        if (age > 18) {
            if (bmi < 18.5)
                return new Result(bmi, Category.UNDERWEIGHT, false, false);
            if (bmi < 23)
                return new Result(bmi, Category.NORMAL, false, false);
            if (bmi < 25)
                return new Result(bmi, Category.OVERWEIGHT, false, false);

            return new Result(bmi, Category.OBESE, false, false);
        }

        double chartBmi = Math.round(bmi * 10.0) / 10.0;
        double[][] chart = male ? BOYS : GIRLS;
        double[] limits = chart[age - 6];

        if (chartBmi <= limits[0])
            return new Result(bmi, Category.UNDERWEIGHT, true, false);

        if (chartBmi <= limits[1])
            return new Result(bmi, Category.UNDERWEIGHT, false, false);

        if (chartBmi <= limits[2])
            return new Result(bmi, Category.NORMAL, false, false);

        if (chartBmi <= limits[3])
            return new Result(bmi, Category.OVERWEIGHT, false, false);

        return new Result(bmi, Category.OVERWEIGHT, false, true);
    }
}
