
package com.example.smartbudgetmanager;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;

public class DonutChartView extends View {

    private Paint chartPaint;
    private Paint centerValuePaint;
    private Paint centerTitlePaint;

    private float[] values = new float[0];
    private int[] colors = new int[0];

    private String centerTitle = "";
    private String centerValue = "";

    private int backgroundColor;
    private int textColor;

    public DonutChartView(Context context) {
        super(context);
        initialize();
    }

    public DonutChartView(Context context, AttributeSet attrs) {
        super(context, attrs);
        initialize();
    }

    public DonutChartView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        initialize();
    }

    private void initialize() {

        chartPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        chartPaint.setStyle(Paint.Style.STROKE);
        chartPaint.setStrokeCap(Paint.Cap.ROUND);

        centerValuePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        centerValuePaint.setTextAlign(Paint.Align.CENTER);
        centerValuePaint.setFakeBoldText(true);

        centerTitlePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        centerTitlePaint.setTextAlign(Paint.Align.CENTER);

        setBackgroundColor(android.graphics.Color.TRANSPARENT);
    }

    public void setChartData(
            float[] chartValues,
            int[] chartColors,
            String title,
            String value,
            int trackColor,
            int labelColor
    ) {

        values = chartValues == null ? new float[0] : chartValues.clone();
        colors = chartColors == null ? new int[0] : chartColors.clone();

        centerTitle = title == null ? "" : title;
        centerValue = value == null ? "" : value;

        backgroundColor = trackColor;
        textColor = labelColor;

        setContentDescription(centerTitle + " " + centerValue);

        invalidate();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        float width = getWidth();
        float height = getHeight();

        float size = Math.min(width, height);

        if (size <= 0) {
            return;
        }

        float centerX = width / 2f;
        float centerY = height / 2f;

        float strokeWidth = size * 0.13f;
        float radius = (size - strokeWidth) / 2f;

        chartPaint.setStrokeWidth(strokeWidth);

        RectF chartRect = new RectF(
                centerX - radius,
                centerY - radius,
                centerX + radius,
                centerY + radius
        );

        // Draw background ring
        chartPaint.setColor(backgroundColor);

        canvas.drawArc(
                chartRect,
                0,
                360,
                false,
                chartPaint
        );

        // Calculate total values
        float total = 0f;

        for (float value : values) {
            if (value > 0) {
                total += value;
            }
        }

        // Draw chart sections
        if (total > 0 && colors.length > 0) {

            float startAngle = -90f;
            float gapAngle = 2.5f;

            for (int i = 0; i < values.length; i++) {

                if (values[i] > 0) {

                    float sweepAngle = (values[i] / total) * 360f;

                    if (sweepAngle > gapAngle) {

                        float visibleSweep = sweepAngle - gapAngle;

                        chartPaint.setColor(colors[i % colors.length]);

                        canvas.drawArc(
                                chartRect,
                                startAngle + gapAngle / 2f,
                                visibleSweep,
                                false,
                                chartPaint
                        );
                    }

                    startAngle += sweepAngle;
                }
            }
        }

        // Draw center value
        centerValuePaint.setColor(textColor);
        centerValuePaint.setTextSize(size * 0.105f);

        float valueBaseline = centerY + size * 0.015f;

        drawCenteredText(
                canvas,
                centerValue,
                centerX,
                valueBaseline,
                centerValuePaint,
                size * 0.62f
        );

        // Draw center title
        centerTitlePaint.setColor(textColor);
        centerTitlePaint.setTextSize(size * 0.060f);
        centerTitlePaint.setAlpha(190);

        float titleBaseline = centerY + size * 0.14f;

        drawCenteredText(
                canvas,
                centerTitle,
                centerX,
                titleBaseline,
                centerTitlePaint,
                size * 0.65f
        );
    }

    private void drawCenteredText(
            Canvas canvas,
            String text,
            float centerX,
            float baseline,
            Paint paint,
            float maxWidth
    ) {

        if (text == null || text.isEmpty()) {
            return;
        }

        float textWidth = paint.measureText(text);

        if (textWidth > maxWidth && textWidth > 0) {
            float scale = maxWidth / textWidth;
            paint.setTextScaleX(scale);
        } else {
            paint.setTextScaleX(1f);
        }

        canvas.drawText(
                text,
                centerX,
                baseline,
                paint
        );

        paint.setTextScaleX(1f);
    }
}
