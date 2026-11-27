package com.example.myapplication.records;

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

public final class RecordsDb extends SQLiteOpenHelper {
    public static final String CREATE_SQL =
            "CREATE TABLE records (" +
            "_id INTEGER PRIMARY KEY AUTOINCREMENT," +
            "owner TEXT NOT NULL," +
            "day TEXT NOT NULL," +
            "title TEXT NOT NULL," +
            "amount_cents INTEGER NOT NULL CHECK(amount_cents > 0))";

    public RecordsDb(Context context) {
        super(context.getApplicationContext(), "records_lab.db", null, 1);
    }

    @Override public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_SQL);
        db.execSQL("CREATE INDEX idx_records_owner_day ON records(owner, day)");
    }

    @Override public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Add explicit ALTER TABLE migrations here when DB_VERSION changes.
        // Never silently DROP TABLE: it would destroy the user's saved records.
    }

    public static boolean validDay(String value) {
        if (value == null || !value.matches("[0-9]{4}-[0-9]{2}-[0-9]{2}")) return false;
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
        format.setLenient(false);
        ParsePosition pos = new ParsePosition(0);
        Date result = format.parse(value, pos);
        return result != null && pos.getIndex() == value.length();
    }

    public static String nextMonth(String month) {
        if (month == null || !month.matches("[0-9]{4}-[0-9]{2}")) {
            throw new IllegalArgumentException("Invalid month");
        }
        if (!validDay(month + "-01")) throw new IllegalArgumentException("Invalid month");
        Calendar calendar = Calendar.getInstance();
        calendar.clear();
        calendar.set(Integer.parseInt(month.substring(0, 4)),
                Integer.parseInt(month.substring(5, 7)) - 1, 1);
        calendar.add(Calendar.MONTH, 1);
        return new SimpleDateFormat("yyyy-MM", Locale.US).format(calendar.getTime());
    }

    private static String literalLike(String input) {
        return "%" + input.replace("!", "!!").replace("%", "!%").replace("_", "!_") + "%";
    }

    public List<Record> query(String owner, String month, String keyword, boolean byAmount) {
        String where = "owner = ? AND day >= ? AND day < ? AND title LIKE ? ESCAPE '!'";
        String[] args = {owner, month + "-01", nextMonth(month) + "-01", literalLike(keyword)};
        // ORDER BY accepts only this whitelist, never raw user input.
        String order = byAmount ? "amount_cents DESC, day DESC, _id DESC"
                : "day DESC, _id DESC";
        List<Record> rows = new ArrayList<>();
        try (Cursor cursor = getReadableDatabase().query("records",
                new String[]{"_id", "owner", "day", "title", "amount_cents"},
                where, args, null, null, order)) {
            while (cursor.moveToNext()) {
                rows.add(new Record(cursor.getLong(0), cursor.getString(1),
                        cursor.getString(2), cursor.getString(3), cursor.getLong(4)));
            }
        }
        return rows;
    }

    public void save(long id, String owner, String day, String title, long cents) {
        if (owner.trim().isEmpty() || title.trim().isEmpty() || !validDay(day) || cents <= 0) {
            throw new IllegalArgumentException("Invalid record");
        }
        ContentValues values = new ContentValues();
        values.put("owner", owner);
        values.put("day", day);
        values.put("title", title);
        values.put("amount_cents", cents);
        SQLiteDatabase db = getWritableDatabase();
        if (id < 0) {
            db.insertOrThrow("records", null, values);
        } else {
            int changed = db.update("records", values, "_id = ? AND owner = ?",
                    new String[]{Long.toString(id), owner});
            if (changed != 1) throw new IllegalStateException("Record no longer exists");
        }
    }

    public void delete(long id, String owner) {
        int changed = getWritableDatabase().delete("records", "_id = ? AND owner = ?",
                new String[]{Long.toString(id), owner});
        if (changed != 1) throw new IllegalStateException("Record no longer exists");
    }

    public void addDemoIfEmpty(String month) {
        // Demo records live in a separate owner. They never replace real user records.
        SQLiteDatabase db = getWritableDatabase();
        db.beginTransaction();
        try {
            if (query("DEMO", month, "", false).isEmpty()) {
                int[] days = {1, 8, 15, 22};
                long[] cents = {1500, 2200, 1800, 3200};
                for (int i = 0; i < days.length; i++) {
                    save(-1, "DEMO", String.format(Locale.US, "%s-%02d", month, days[i]),
                            "DEMO " + (i + 1), cents[i]);
                }
            }
            db.setTransactionSuccessful();
        } finally {
            db.endTransaction();
        }
    }
}
