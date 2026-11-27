package com.example.myapplication.records;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.example.myapplication.R;

import java.math.BigDecimal;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

/** X = calendar day; Y = sum of the filtered records on that day. */
public final class DailyChartView extends View {
    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final TreeMap<Integer, Double> points = new TreeMap<>();
    private int daysInMonth = 31;

    public DailyChartView(Context context) { super(context); }
    public DailyChartView(Context context, AttributeSet attrs) { super(context, attrs); }
    public DailyChartView(Context context, AttributeSet attrs, int style) { super(context, attrs, style); }

    public void setRecords(List<Record> records, String month) {
        TreeMap<Integer, BigDecimal> totals = new TreeMap<>();
        for (Record row : records) {
            int day = Integer.parseInt(row.day.substring(8, 10));
            BigDecimal previous = totals.get(day);
            totals.put(day, (previous == null ? BigDecimal.ZERO : previous)
                    .add(BigDecimal.valueOf(row.amountCents, 2)));
        }
        points.clear();
        for (Map.Entry<Integer, BigDecimal> entry : totals.entrySet()) {
            points.put(entry.getKey(), entry.getValue().doubleValue());
        }
        Calendar calendar = Calendar.getInstance();
        calendar.clear();
        calendar.set(Integer.parseInt(month.substring(0, 4)),
                Integer.parseInt(month.substring(5, 7)) - 1, 1);
        daysInMonth = calendar.getActualMaximum(Calendar.DAY_OF_MONTH);
        invalidate();
    }

    private float dp(float value) { return value * getResources().getDisplayMetrics().density; }

    @Override protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float left = dp(65), right = getWidth() - dp(18);
        float top = dp(20), bottom = getHeight() - dp(36);
        if (right <= left || bottom <= top) return;
        paint.setTextSize(dp(11));
        paint.setStrokeWidth(dp(1));
        paint.setColor(Color.DKGRAY);
        canvas.drawLine(left, bottom, right, bottom, paint);
        canvas.drawLine(left, top, left, bottom, paint);
        if (points.isEmpty()) {
            canvas.drawText(getContext().getString(R.string.no_records), left + dp(8), top + dp(22), paint);
            return;
        }
        double maximum = 1;
        for (double value : points.values()) maximum = Math.max(maximum, value);
        maximum *= 1.1;
        for (int tick = 0; tick <= 4; tick++) {
            float y = bottom - (bottom - top) * tick / 4f;
            paint.setColor(Color.LTGRAY);
            canvas.drawLine(left, y, right, y, paint);
            paint.setColor(Color.DKGRAY);
            canvas.drawText(String.format(Locale.US, "%.3g", maximum * tick / 4),
                    dp(2), y + dp(4), paint);
        }
        int[] labels = {1, 8, 15, 22, daysInMonth};
        for (int day : labels) {
            float x = left + (right - left) * (day - 1) / (daysInMonth - 1f);
            canvas.drawText(Integer.toString(day), x - dp(5), bottom + dp(18), paint);
        }
        paint.setColor(Color.rgb(26, 108, 172));
        paint.setStrokeWidth(dp(2));
        Float previousX = null, previousY = null;
        for (Map.Entry<Integer, Double> point : points.entrySet()) {
            float x = left + (right - left) * (point.getKey() - 1) / (daysInMonth - 1f);
            float y = bottom - (float) (point.getValue() / maximum) * (bottom - top);
            if (previousX != null) canvas.drawLine(previousX, previousY, x, y, paint);
            canvas.drawCircle(x, y, dp(4), paint);
            previousX = x;
            previousY = y;
        }
    }
}
