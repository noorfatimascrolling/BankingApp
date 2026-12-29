package com.example.minibankingapp.ui.custom;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class PremiumCardView extends FrameLayout {
    private Paint cardPaint;
    private Paint shadowPaint;
    private Path cardPath;
    private float cornerRadius = 64f;
    private float cutoutRadius = 85f; // Roughly matching FAB size + margin

    public PremiumCardView(@NonNull Context context) {
        super(context);
        init();
    }

    public PremiumCardView(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init() {
        setWillNotDraw(false);
        setLayerType(LAYER_TYPE_SOFTWARE, null);
        
        cardPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        
        shadowPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        shadowPaint.setColor(Color.BLACK);
        shadowPaint.setAlpha(50);
        shadowPaint.setShadowLayer(35, 0, 15, Color.argb(90, 0, 0, 0));

        cardPath = new Path();
    }

    @Override
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        
        Shader shader = new LinearGradient(0, 0, w, h,
                new int[]{
                    Color.parseColor("#3E3E3E"),
                    Color.parseColor("#1A1A1A"),
                    Color.parseColor("#000000")
                },
                new float[]{0f, 0.5f, 1f},
                Shader.TileMode.CLAMP);
        cardPaint.setShader(shader);

        updatePath(w, h);
    }

    private void updatePath(int w, int h) {
        cardPath.reset();
        
        // Slightly inset for shadow
        RectF mainRect = new RectF(15, 10, w - 15, h - 10);
        cardPath.addRoundRect(mainRect, cornerRadius, cornerRadius, Path.Direction.CW);

        float centerX = w / 2f;
        float bottomY = h - 10;
        
        Path cutoutPath = new Path();
        cutoutPath.addCircle(centerX, bottomY, cutoutRadius, Path.Direction.CW);
        
        cardPath.op(cutoutPath, Path.Op.DIFFERENCE);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        
        canvas.drawPath(cardPath, shadowPaint);
        canvas.drawPath(cardPath, cardPaint);
        
        // Pattern
        Paint patternPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        patternPaint.setStyle(Paint.Style.STROKE);
        patternPaint.setStrokeWidth(1.5f);
        patternPaint.setColor(Color.WHITE);
        patternPaint.setAlpha(6);
        for (int i = -getWidth(); i < getWidth(); i += 15) {
            canvas.drawLine(i, 0, i + getWidth(), getHeight(), patternPaint);
        }

        // Border
        Paint borderPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        borderPaint.setStyle(Paint.Style.STROKE);
        borderPaint.setStrokeWidth(2.5f);
        borderPaint.setColor(Color.WHITE);
        borderPaint.setAlpha(30);
        canvas.drawPath(cardPath, borderPaint);
    }
}
