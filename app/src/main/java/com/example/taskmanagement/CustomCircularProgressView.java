package com.example.taskmanagement;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;

import androidx.annotation.Nullable;
public class CustomCircularProgressView extends View {

    private Paint paint;
    private int progress = 0;
    private String centerText = "0";

    private final int greenColor = Color.rgb(16, 185, 129);
    private final int trackColor = Color.rgb(36, 92, 90);

    public CustomCircularProgressView(Context context, AttributeSet attrs) {
        super(context, attrs);

        paint = new Paint(Paint.ANTI_ALIAS_FLAG);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(7 * getResources()
                .getDisplayMetrics().density);
        paint.setStrokeCap(Paint.Cap.ROUND);
    }

    public void setProgress(int progress) {
        this.progress = Math.max(0, Math.min(progress, 100));
        invalidate();
    }

    public void setCenterText(String text) {
        this.centerText = text;
        invalidate();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        float centerX = getWidth() / 2f;
        float centerY = getHeight() / 2f;

        float radius = Math.min(centerX, centerY) -
                paint.getStrokeWidth();

        RectF rect = new RectF(
                centerX - radius,
                centerY - radius,
                centerX + radius,
                centerY + radius
        );

        // Background circle
        paint.setColor(trackColor);
        canvas.drawArc(rect, 0, 360, false, paint);

        // Green progress arc
        paint.setColor(greenColor);
        canvas.drawArc(
                rect,
                -90,
                progress * 3.6f,
                false,
                paint
        );

        // Center text
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(greenColor);
        paint.setTextSize(16 * getResources()
                .getDisplayMetrics().density);
        paint.setTextAlign(Paint.Align.CENTER);

        Paint.FontMetrics metrics = paint.getFontMetrics();

        float textY = centerY -
                (metrics.ascent + metrics.descent) / 2;

        canvas.drawText(centerText, centerX, textY, paint);

        paint.setStyle(Paint.Style.STROKE);
    }
}
