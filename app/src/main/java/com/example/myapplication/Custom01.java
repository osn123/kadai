package com.example.myapplication;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.View;

public class Custom01 extends View {
    Bitmap bitmap; //この行を追加
    public Custom01(Context context) {
        super(context);
        bitmap = BitmapFactory.decodeResource( //この行を追加
                getResources(),R.drawable.error); //この行を追加

    }
    @Override
    public void onDraw(Canvas canvas){
        Paint paint = new Paint();
        canvas.drawBitmap(bitmap,100,100,paint); //この行を追加
    }
}
