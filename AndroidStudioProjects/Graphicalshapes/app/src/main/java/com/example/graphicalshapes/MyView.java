package com.example.graphicalshapes;  // change package if needed

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.View;

public class MyView extends View {
    Paint paint;

    public MyView(Context context) {
        super(context);
        paint = new Paint();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        // Background color
        canvas.drawColor(Color.LTGRAY);

        // Set paint color and stroke width
        paint.setColor(Color.BLUE);
        paint.setStrokeWidth(5);

        // Draw Line
        canvas.drawLine(100, 100, 500, 100, paint);

        // Draw Rectangle
        paint.setColor(Color.RED);
        canvas.drawRect(150, 150, 450, 300, paint);

        // Draw Circle
        paint.setColor(Color.GREEN);
        canvas.drawCircle(300, 500, 100, paint);

        // Draw Text
        paint.setColor(Color.BLACK);
        paint.setTextSize(40);
        canvas.drawText("Basic Graphics Demo", 100, 700, paint);

        // Draw Oval (bonus)
        paint.setColor(Color.MAGENTA);
        canvas.drawOval(200, 800, 500, 950, paint);
    }
}
