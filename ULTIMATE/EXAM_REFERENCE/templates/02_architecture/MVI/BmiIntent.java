
package com.example.bmi.mvi;

public abstract class BmiIntent {

    private BmiIntent() {
    }

    public static final class Calculate extends BmiIntent {

        public final int age;
        public final boolean male;
        public final double heightCm;
        public final double weightKg;

        public Calculate(
                int age,
                boolean male,
                double heightCm,
                double weightKg
        ) {
            this.age = age;
            this.male = male;
            this.heightCm = heightCm;
            this.weightKg = weightKg;
        }
    }
}
