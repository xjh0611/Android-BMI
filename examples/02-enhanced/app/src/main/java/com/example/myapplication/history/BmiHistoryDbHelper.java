package com.example.myapplication.history;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class BmiHistoryDbHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "bmi_history.db";
    private static final int DATABASE_VERSION = 1;

    public static final String TABLE_RECORDS = "bmi_records";
    private static final String COL_DATE = "record_date";
    private static final String COL_BMI = "bmi";
    private static final String COL_AGE = "age";
    private static final String COL_GENDER = "gender";
    private static final String COL_HEIGHT = "height_cm";
    private static final String COL_WEIGHT = "weight_kg";
    private static final String COL_DEMO = "is_demo";

    public BmiHistoryDbHelper(Context context) {
        super(context.getApplicationContext(), DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String sql = "CREATE TABLE " + TABLE_RECORDS + " ("
                + COL_DATE + " TEXT PRIMARY KEY, "
                + COL_BMI + " REAL NOT NULL, "
                + COL_AGE + " INTEGER NOT NULL, "
                + COL_GENDER + " TEXT NOT NULL, "
                + COL_HEIGHT + " REAL NOT NULL, "
                + COL_WEIGHT + " REAL NOT NULL, "
                + COL_DEMO + " INTEGER NOT NULL DEFAULT 0"
                + ")";
        db.execSQL(sql);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Version 1 is the initial schema. Add migration code here if the schema changes.
    }

    public void saveTodayRecord(int age, String gender, double heightCm,
                                double weightKg, double bmi) {
        String today = formatDate(new Date());

        ContentValues values = new ContentValues();
        values.put(COL_DATE, today);
        values.put(COL_BMI, bmi);
        values.put(COL_AGE, age);
        values.put(COL_GENDER, gender);
        values.put(COL_HEIGHT, heightCm);
        values.put(COL_WEIGHT, weightKg);
        values.put(COL_DEMO, 0);

        // record_date is the primary key. A later calculation on the same day
        // replaces that day's previous result.
        long rowId = getWritableDatabase().insertWithOnConflict(
                TABLE_RECORDS, null, values, SQLiteDatabase.CONFLICT_REPLACE
        );
        if (rowId == -1) throw new IllegalStateException("BMI record could not be saved");
    }

    public List<BmiRecord> getRecordsSince(String startDate) {
        List<BmiRecord> records = new ArrayList<>();

        String[] columns = {
                COL_DATE, COL_BMI, COL_AGE, COL_GENDER,
                COL_HEIGHT, COL_WEIGHT, COL_DEMO
        };

        try (Cursor cursor = getReadableDatabase().query(
                TABLE_RECORDS,
                columns,
                COL_DATE + " >= ? AND " + COL_DATE + " <= ?",
                new String[]{startDate, formatDate(new Date())},
                null,
                null,
                COL_DATE + " ASC"
        )) {
            while (cursor.moveToNext()) {
                records.add(new BmiRecord(
                        cursor.getString(0),
                        cursor.getDouble(1),
                        cursor.getInt(2),
                        cursor.getString(3),
                        cursor.getDouble(4),
                        cursor.getDouble(5),
                        cursor.getInt(6) == 1
                ));
            }
        }

        return records;
    }

    public int insertDemoRecords() {
        int inserted = 0;
        int[] daysAgo = {27, 20, 13, 6, 1};
        double[] bmiValues = {24.8, 24.1, 23.5, 22.9, 22.4};

        SQLiteDatabase db = getWritableDatabase();
        db.beginTransaction();
        try {
            for (int i = 0; i < daysAgo.length; i++) {
                Calendar calendar = Calendar.getInstance();
                calendar.add(Calendar.DAY_OF_YEAR, -daysAgo[i]);
                String date = formatDate(calendar.getTime());

                double height = 175.0;
                double weight = bmiValues[i] * (height / 100.0) * (height / 100.0);

                ContentValues values = new ContentValues();
                values.put(COL_DATE, date);
                values.put(COL_BMI, bmiValues[i]);
                values.put(COL_AGE, 21);
                values.put(COL_GENDER, "Male");
                values.put(COL_HEIGHT, height);
                values.put(COL_WEIGHT, weight);
                values.put(COL_DEMO, 1);

                long result = db.insertWithOnConflict(
                        TABLE_RECORDS, null, values, SQLiteDatabase.CONFLICT_IGNORE
                );
                if (result != -1) inserted++;
            }
            db.setTransactionSuccessful();
        } finally {
            db.endTransaction();
        }
        return inserted;
    }

    public static String getDateDaysAgo(int days) {
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DAY_OF_YEAR, -days);
        return formatDate(calendar.getTime());
    }

    private static String formatDate(Date date) {
        return new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(date);
    }
}
