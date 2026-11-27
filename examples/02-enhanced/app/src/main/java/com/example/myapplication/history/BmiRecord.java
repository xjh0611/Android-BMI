package com.example.myapplication.history;

public class BmiRecord {
    public final String date;
    public final double bmi;
    public final int age;
    public final String gender;
    public final double heightCm;
    public final double weightKg;
    public final boolean demo;

    public BmiRecord(String date, double bmi, int age, String gender,
                     double heightCm, double weightKg, boolean demo) {
        this.date = date;
        this.bmi = bmi;
        this.age = age;
        this.gender = gender;
        this.heightCm = heightCm;
        this.weightKg = weightKg;
        this.demo = demo;
    }
}
