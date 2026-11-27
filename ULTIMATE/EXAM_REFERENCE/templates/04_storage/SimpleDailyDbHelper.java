package com.example.bmi.history;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class SimpleDailyDbHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "daily_records.db";
    private static final int DB_VERSION = 1;
    private static final String TABLE = "records";

    public SimpleDailyDbHelper(Context context) {
        super(context.getApplicationContext(), DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE + " (" +
                "record_date TEXT PRIMARY KEY, " +
                "value REAL NOT NULL, " +
                "note TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Add ALTER TABLE migration statements here when the schema changes.
    }

    // One record per date. A second save for the same date replaces the first.
    public long saveLatestForDate(String date, double value, String note) {
        SQLiteDatabase db = getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("record_date", date);
        values.put("value", value);
        values.put("note", note);

        return db.insertWithOnConflict(
                TABLE, null, values, SQLiteDatabase.CONFLICT_REPLACE);
    }

    public List<SimpleDailyRecord> getAllRecords() {
        List<SimpleDailyRecord> result = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();

        try (Cursor cursor = db.query(
                TABLE,
                new String[]{"record_date", "value", "note"},
                null, null, null, null,
                "record_date ASC")) {

            while (cursor.moveToNext()) {
                String date = cursor.getString(
                        cursor.getColumnIndexOrThrow("record_date"));
                double value = cursor.getDouble(
                        cursor.getColumnIndexOrThrow("value"));
                String note = cursor.getString(
                        cursor.getColumnIndexOrThrow("note"));
                result.add(new SimpleDailyRecord(date, value, note));
            }
        }
        return result;
    }

    public int updateValue(String date, double newValue) {
        ContentValues values = new ContentValues();
        values.put("value", newValue);

        return getWritableDatabase().update(
                TABLE, values, "record_date = ?", new String[]{date});
    }

    public int deleteDate(String date) {
        return getWritableDatabase().delete(
                TABLE, "record_date = ?", new String[]{date});
    }
}
