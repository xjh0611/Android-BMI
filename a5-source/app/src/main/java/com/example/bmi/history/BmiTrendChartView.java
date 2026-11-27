package com.example.bmi.history;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class BmiTrendChartView extends View {

    private final Paint gridPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint axisPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint linePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint pointPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint textPaint = new Paint(Paint.ANTI_ALIAS_FLAG);

    private List<BmiRecord> records = new ArrayList<>();

    public BmiTrendChartView(Context context) {
        super(context);
        init();
    }

    public BmiTrendChartView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public BmiTrendChartView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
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
        pointPaint.setStyle(Paint.Style.FILL);

        textPaint.setColor(0xFF475569);
        textPaint.setTextSize(dp(11));
    }

    public void setRecords(List<BmiRecord> records) {
        this.records = records == null
                ? new ArrayList<>()
                : new ArrayList<>(records);
        invalidate();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        float left = dp(48);
        float right = getWidth() - dp(18);
        float top = dp(22);
        float bottom = getHeight() - dp(42);

        if (records.isEmpty()) {
            textPaint.setTextAlign(Paint.Align.CENTER);
            canvas.drawText(
                    getContext().getString(com.example.bmi.R.string.history_empty),
                    getWidth() / 2f,
                    getHeight() / 2f,
                    textPaint
            );
            return;
        }

        double min = Double.MAX_VALUE;
        double max = -Double.MAX_VALUE;
        for (BmiRecord record : records) {
            min = Math.min(min, record.bmi);
            max = Math.max(max, record.bmi);
        }

        min = Math.floor(min - 1.0);
        max = Math.ceil(max + 1.0);
        if (max - min < 2.0) {
            min -= 1.0;
            max += 1.0;
        }

        // Horizontal grid lines and Y-axis labels.
        textPaint.setTextAlign(Paint.Align.RIGHT);
        for (int i = 0; i <= 4; i++) {
            float y = bottom - (bottom - top) * i / 4f;
            canvas.drawLine(left, y, right, y, gridPaint);
            double value = min + (max - min) * i / 4.0;
            canvas.drawText(String.format(Locale.US, "%.1f", value),
                    left - dp(8), y + dp(4), textPaint);
        }

        canvas.drawLine(left, top, left, bottom, axisPaint);
        canvas.drawLine(left, bottom, right, bottom, axisPaint);

        Path path = new Path();
        int count = records.size();

        for (int i = 0; i < count; i++) {
            BmiRecord record = records.get(i);
            float x = count == 1
                    ? (left + right) / 2f
                    : left + (right - left) * i / (count - 1f);
            float y = bottom - (float) ((record.bmi - min) / (max - min))
                    * (bottom - top);

            if (i == 0) path.moveTo(x, y);
            else path.lineTo(x, y);
        }

        canvas.drawPath(path, linePaint);

        // Draw data points and date labels.
        textPaint.setTextAlign(Paint.Align.CENTER);
        for (int i = 0; i < count; i++) {
            BmiRecord record = records.get(i);
            float x = count == 1
                    ? (left + right) / 2f
                    : left + (right - left) * i / (count - 1f);
            float y = bottom - (float) ((record.bmi - min) / (max - min))
                    * (bottom - top);

            canvas.drawCircle(x, y, dp(4.5f), pointPaint);

            String dateLabel = record.date.length() >= 10
                    ? record.date.substring(5)
                    : record.date;
            canvas.drawText(dateLabel, x, bottom + dp(22), textPaint);
            canvas.drawText(String.format(Locale.US, "%.1f", record.bmi),
                    x, y - dp(10), textPaint);
        }
    }

    private float dp(float value) {
        return value * getResources().getDisplayMetrics().density;
    }
}
