package com.example.myapplication.storage;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * One latest value for each (user, local calendar date).
 * Call database methods from a worker thread, then render on the main thread.
 */
public final class UserDailyDb extends SQLiteOpenHelper {
    public static final class Point {
        public final String userId;
        public final String date;
        public final double value;
        Point(String userId, String date, double value) {
            this.userId = userId;
            this.date = date;
            this.value = value;
        }
    }

    public UserDailyDb(Context context) {
        super(context.getApplicationContext(), "user_daily.db", null, 1);
    }

    @Override public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE daily_values (" +
                "user_id TEXT NOT NULL, record_date TEXT NOT NULL," +
                "value REAL NOT NULL, PRIMARY KEY(user_id, record_date))");
    }

    @Override public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Add explicit migrations before increasing the database version.
    }

    private static Date parseDate(String input) {
        if (input == null || !input.matches("[0-9]{4}-[0-9]{2}-[0-9]{2}")) {
            throw new IllegalArgumentException("Use yyyy-MM-dd");
        }
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
        format.setLenient(false);
        ParsePosition position = new ParsePosition(0);
        Date parsed = format.parse(input, position);
        if (parsed == null || position.getIndex() != input.length()) {
            throw new IllegalArgumentException("Invalid calendar date");
        }
        return parsed;
    }

    private static void requireUser(String userId) {
        if (userId == null || userId.trim().isEmpty()) {
            throw new IllegalArgumentException("User required");
        }
    }

    public void saveLatest(String userId, String date, double value) {
        requireUser(userId);
        parseDate(date);
        if (!Double.isFinite(value)) throw new IllegalArgumentException("Finite value required");
        ContentValues values = new ContentValues();
        values.put("value", value);
        SQLiteDatabase db = getWritableDatabase();
        db.beginTransaction();
        try {
            int updated = db.update("daily_values", values,
                    "user_id = ? AND record_date = ?", new String[]{userId, date});
            if (updated == 0) {
                values.put("user_id", userId);
                values.put("record_date", date);
                db.insertOrThrow("daily_values", null, values);
            }
            db.setTransactionSuccessful();
        } finally {
            db.endTransaction();
        }
    }

    public List<Point> queryMonth(String userId, String month) {
        requireUser(userId);
        if (month == null || !month.matches("[0-9]{4}-[0-9]{2}")) {
            throw new IllegalArgumentException("Use yyyy-MM");
        }
        String start = month + "-01";
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(parseDate(start));
        calendar.add(Calendar.MONTH, 1);
        String end = new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(calendar.getTime());
        List<Point> result = new ArrayList<>();
        try (Cursor cursor = getReadableDatabase().query("daily_values",
                new String[]{"user_id", "record_date", "value"},
                "user_id = ? AND record_date >= ? AND record_date < ?",
                new String[]{userId, start, end}, null, null, "record_date ASC")) {
            while (cursor.moveToNext()) {
                result.add(new Point(cursor.getString(0), cursor.getString(1), cursor.getDouble(2)));
            }
        }
        return result;
    }

    public int deleteDay(String userId, String date) {
        requireUser(userId);
        parseDate(date);
        return getWritableDatabase().delete("daily_values",
                "user_id = ? AND record_date = ?", new String[]{userId, date});
    }
}
