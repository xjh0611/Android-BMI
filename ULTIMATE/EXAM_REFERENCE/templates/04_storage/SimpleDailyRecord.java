package com.example.bmi.history;

public class SimpleDailyRecord {
    public final String date;   // yyyy-MM-dd
    public final double value;
    public final String note;

    public SimpleDailyRecord(String date, double value, String note) {
        this.date = date;
        this.value = value;
        this.note = note;
    }
}
