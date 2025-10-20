package com.example.mypaint;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.View;

import androidx.annotation.NonNull;

public class MyDraw extends View {
    public MyDraw(Context context) {
        super(context);
        fillsRandom();
    }

    Paint paint = new Paint();
    int N =2000;
    int[] x = new int[N];
    int[] y = new int[N];
    int[] R = new int[N];
    int[] G = new int[N];
    int[] B = new int[N];
    int[] A = new int[N];
    int[] vx = new int[N];
    int[] vy = new int[N];


    public void fillsRandom() {
        for (int i = 0; i < N; i++) {
            x[i] = 200 + (int) (Math.random() * 300);
            y[i] = 200 + (int) (Math.random() * 300);
            R[i] = (int) (Math.random() * 256);
            G[i] = (int) (Math.random() * 256);
            B[i] = (int) (Math.random() * 256);
            A[i] = (int) (Math.random() * 256);
            vx[i] = -3 + (int) (Math.random() * 6);
            vy[i] = -3 + (int) (Math.random() * 6);
        }
    }


    @Override
    protected void onDraw(@NonNull Canvas canvas) {
        super.onDraw(canvas);

        int radius = 50;
        for (int i = 0; i < N; i++) {
            paint.setColor(Color.argb(A[i],R[i], G[i], B[i]));
            canvas.drawCircle(x[i], y[i], radius, paint);
            if (x[i] + radius > canvas.getWidth() || x[i] < radius) {
                vx[i] = -vx[i];
            }
            if (y[i] + radius > canvas.getHeight() || y[i] < radius) {
                vy[i] = -vy[i];

            }
            x[i] += vx[i];
            y[i] += vy[i];

        }


        invalidate();


    }
}
