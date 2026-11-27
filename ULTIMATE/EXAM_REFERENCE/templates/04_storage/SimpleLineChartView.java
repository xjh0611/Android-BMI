package com.example.bmi.history;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;

import java.util.ArrayList;
import java.util.List;

public class SimpleLineChartView extends View {

    private final Paint axisPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint linePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint pointPaint = new Paint(Paint.ANTI_ALIAS_FLAG);

    private List<Float> values = new ArrayList<>();

    public SimpleLineChartView(Context context) {
        super(context);
        init();
    }

    public SimpleLineChartView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init() {
        axisPaint.setColor(0xFF666666);
        axisPaint.setStrokeWidth(dp(1));

        linePaint.setColor(0xFF6750A4);
        linePaint.setStrokeWidth(dp(3));
        linePaint.setStyle(Paint.Style.STROKE);

        pointPaint.setColor(0xFF6750A4);
        pointPaint.setStyle(Paint.Style.FILL);
    }

    public void setValues(List<Float> newValues) {
        values = new ArrayList<>(newValues);
        invalidate();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        float left = dp(36);
        float right = getWidth() - dp(16);
        float top = dp(16);
        float bottom = getHeight() - dp(28);

        canvas.drawLine(left, top, left, bottom, axisPaint);
        canvas.drawLine(left, bottom, right, bottom, axisPaint);

        if (values.isEmpty()) return;

        float min = values.get(0);
        float max = values.get(0);
        for (float v : values) {
            min = Math.min(min, v);
            max = Math.max(max, v);
        }
        if (max == min) {
            min -= 1;
            max += 1;
        }

        Path path = new Path();
        int count = values.size();

        for (int i = 0; i < count; i++) {
            float x = count == 1
                    ? (left + right) / 2f
                    : left + (right - left) * i / (count - 1f);

            float value = values.get(i);
            float y = bottom - (value - min) / (max - min) * (bottom - top);

            if (i == 0) path.moveTo(x, y);
            else path.lineTo(x, y);

            canvas.drawCircle(x, y, dp(4), pointPaint);
        }

        canvas.drawPath(path, linePaint);
    }

    private float dp(float value) {
        return value * getResources().getDisplayMetrics().density;
    }
}
