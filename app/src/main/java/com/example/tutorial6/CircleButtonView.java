package com.example.tutorial6;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

public class CircleButtonView extends View {

    private Paint paintCircle;
    private Paint paintSymbol;
    private boolean isPlus = true;   // true = +, false = -

    public CircleButtonView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init() {
        paintCircle = new Paint();
        paintCircle.setAntiAlias(true);

        paintSymbol = new Paint();
        paintSymbol.setColor(Color.WHITE);
        paintSymbol.setStrokeWidth(10);
        paintSymbol.setAntiAlias(true);
        paintSymbol.setStrokeCap(Paint.Cap.ROUND);
    }
    public void setPlus(boolean plus) {
        isPlus = plus;
        if (plus) {
            paintCircle.setColor(Color.parseColor("#4CAF50"));
        } else {
            paintCircle.setColor(Color.parseColor("#F44336"));
        }
        invalidate();
    }

    public void setColor(int color) {
        paintCircle.setColor(color);
        invalidate();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        float width = getWidth();
        float height = getHeight();
        float radius = Math.min(width, height) / 2f;

        canvas.drawCircle(width / 2f, height / 2f, radius, paintCircle);

        float centerX = width / 2f;
        float centerY = height / 2f;
        float length = radius * 0.45f;

        canvas.drawLine(centerX - length, centerY, centerX + length, centerY, paintSymbol);

        if (isPlus) {
            canvas.drawLine(centerX, centerY - length, centerX, centerY + length, paintSymbol);
        }
    }
}