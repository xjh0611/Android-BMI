package com.example.myapplication.history;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import com.example.myapplication.R;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

/** A 30-day chart. Horizontal distances represent elapsed calendar days, not row indices. */
public class BmiTrendChartView extends View {
    private final Paint gridPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint axisPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint linePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint pointPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint textPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private List<BmiRecord> records = new ArrayList<>();

    public BmiTrendChartView(Context context) { super(context); init(); }
    public BmiTrendChartView(Context context, AttributeSet attrs) { super(context, attrs); init(); }
    public BmiTrendChartView(Context context, AttributeSet attrs, int style) {
        super(context, attrs, style); init();
    }

    private void init() {
        gridPaint.setColor(0xFFE5E7EB);
        gridPaint.setStrokeWidth(dp(1));
        axisPaint.setColor(0xFF64748B);
        axisPaint.setStrokeWidth(dp(1.2f));
        linePaint.setColor(0xFF6750A4);
        linePaint.setStrokeWidth(dp(2.8f));
        linePaint.setStyle(Paint.Style.STROKE);
        linePaint.setStrokeJoin(Paint.Join.ROUND);
        linePaint.setStrokeCap(Paint.Cap.ROUND);
        pointPaint.setColor(0xFF6750A4);
        textPaint.setColor(0xFF475569);
        textPaint.setTextSize(sp(11));
    }

    public void setRecords(List<BmiRecord> values) {
        records = new ArrayList<>();
        if (values != null) {
            for (BmiRecord value : values) {
                if (value != null && Double.isFinite(value.bmi)
                        && epochDay(value.date) != Long.MIN_VALUE) records.add(value);
            }
            Collections.sort(records, (a, b) -> a.date.compareTo(b.date));
        }
        invalidate();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float left = dp(52), right = getWidth() - dp(22);
        float top = dp(24), bottom = getHeight() - dp(44);
        if (right <= left || bottom <= top) return;
        if (records.isEmpty()) {
            textPaint.setTextAlign(Paint.Align.CENTER);
            canvas.drawText(getContext().getString(R.string.history_empty),
                    getWidth() / 2f, getHeight() / 2f, textPaint);
            return;
        }

        long firstDay = epochDay(BmiHistoryDbHelper.getDateDaysAgo(29));
        long lastDay = epochDay(BmiHistoryDbHelper.getDateDaysAgo(0));
        double min = Double.MAX_VALUE, max = -Double.MAX_VALUE;
        for (BmiRecord record : records) {
            min = Math.min(min, record.bmi);
            max = Math.max(max, record.bmi);
        }
        min = Math.floor(min - 1.0);
        max = Math.ceil(max + 1.0);
        if (!(max > min)) { min = 0; max = Math.max(1, max); }
        double range = max - min;

        textPaint.setTextAlign(Paint.Align.RIGHT);
        for (int i = 0; i <= 4; i++) {
            float y = bottom - (bottom - top) * i / 4f;
            canvas.drawLine(left, y, right, y, gridPaint);
            canvas.drawText(String.format(Locale.US, "%.1f", min + range * i / 4.0),
                    left - dp(8), y + dp(4), textPaint);
        }
        canvas.drawLine(left, top, left, bottom, axisPaint);
        canvas.drawLine(left, bottom, right, bottom, axisPaint);

        Path path = new Path();
        boolean started = false;
        for (BmiRecord record : records) {
            long day = epochDay(record.date);
            if (day < firstDay || day > lastDay) continue;
            float x = xForDay(day, firstDay, lastDay, left, right);
            float y = bottom - (float) ((record.bmi - min) / range) * (bottom - top);
            if (!started) { path.moveTo(x, y); started = true; }
            else path.lineTo(x, y);
        }
        canvas.drawPath(path, linePaint);
        textPaint.setTextAlign(Paint.Align.CENTER);
        for (BmiRecord record : records) {
            long day = epochDay(record.date);
            if (day < firstDay || day > lastDay) continue;
            float x = xForDay(day, firstDay, lastDay, left, right);
            float y = bottom - (float) ((record.bmi - min) / range) * (bottom - top);
            canvas.drawCircle(x, y, dp(4), pointPaint);
            // Avoid 30 overlapping numeric labels; all exact values remain in the list below.
            if (records.size() <= 6) {
                canvas.drawText(String.format(Locale.US, "%.1f", record.bmi), x, y - dp(10), textPaint);
            }
        }
        // Fixed date ticks stay legible when there are many records or missing days.
        for (int i = 0; i <= 3; i++) {
            long day = firstDay + Math.round((lastDay - firstDay) * i / 3.0);
            float x = xForDay(day, firstDay, lastDay, left, right);
            textPaint.setTextAlign(i == 0 ? Paint.Align.LEFT : i == 3 ? Paint.Align.RIGHT : Paint.Align.CENTER);
            canvas.drawText(monthDay(day), x, bottom + dp(23), textPaint);
        }
    }

    private static float xForDay(long day, long first, long last, float left, float right) {
        if (last <= first) return (left + right) / 2f;
        return left + (right - left) * (float) (day - first) / (last - first);
    }

    // UTC parsing is used only to number date labels: local dates are still generated by the database.
    // It makes a calendar day exactly one horizontal unit, even across a daylight-saving change.
    private static long epochDay(String text) {
        if (text == null || !text.matches("[0-9]{4}-[0-9]{2}-[0-9]{2}")) return Long.MIN_VALUE;
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
        format.setLenient(false);
        format.setTimeZone(TimeZone.getTimeZone("UTC"));
        ParsePosition position = new ParsePosition(0);
        Date date = format.parse(text, position);
        if (date == null || position.getIndex() != text.length()) return Long.MIN_VALUE;
        return Math.floorDiv(date.getTime(), 86400000L);
    }

    private static String monthDay(long day) {
        SimpleDateFormat format = new SimpleDateFormat("MM-dd", Locale.US);
        format.setTimeZone(TimeZone.getTimeZone("UTC"));
        return format.format(new Date(day * 86400000L));
    }

    private float dp(float value) { return value * getResources().getDisplayMetrics().density; }
    private float sp(float value) { return value * getResources().getDisplayMetrics().scaledDensity; }
}
