package com.example.myapplication.history;

import android.content.Context;

import java.util.List;

public class BmiHistoryRepository {

    private final BmiHistoryDbHelper dbHelper;

    public BmiHistoryRepository(Context context) {
        dbHelper = new BmiHistoryDbHelper(context);
    }

    public void saveTodayRecord(int age, String gender, double heightCm,
                                double weightKg, double bmi) {
        dbHelper.saveTodayRecord(age, gender, heightCm, weightKg, bmi);
    }

    public List<BmiRecord> getLast30Days() {
        String startDate = BmiHistoryDbHelper.getDateDaysAgo(29);
        return dbHelper.getRecordsSince(startDate);
    }

    public int insertDemoRecords() {
        return dbHelper.insertDemoRecords();
    }

    public void close() {
        dbHelper.close();
    }
}
