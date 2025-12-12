package com.example.myapplication;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.Nullable;

public class Custom03 extends View {
    Bitmap bitmap; //この行を追加
    Bitmap bitmap2; //この行を追加

    int color; //この行を追加
    int radi=50; //この行を追加

    String[] str={"YELLOW","CYAN","GREEN"};
    int currentIndex = 0;
    TextView textView; // TextView参照
    TextView textView3; // TextView参照

    public Custom03(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        bitmap = BitmapFactory.decodeResource( //この行を追加
                getResources(),R.drawable.error); //この行を追加

        bitmap2 = BitmapFactory.decodeResource( //この行を追加
                getResources(),R.drawable.p2); //この行を追加

    }
    @Override

    public void onDraw(Canvas canvas){ //この行を追加
        Paint paint = new Paint(); //この行を追加
        //paint.setColor(Color.YELLOW); //この行を追加
        paint.setColor(color); //この行を変更(引数部分)
        canvas.drawCircle(100,100,radi,paint); //この行を追加
    } //この行を追加


    public void setTextView(TextView tv) {
        this.textView = tv;
        updateText();
    }
    public void setTextView3(TextView tv) {
        this.textView = tv;
        updateText();
    }
    private void updateText() {
        if (textView != null) {
            textView.setText(str[currentIndex]);
        }
    }
    private void updateText3() {
        if (textView3 != null) {
            textView3.setText(str[currentIndex]);
        }
    }

    public void changeColorStr() {
        currentIndex = (currentIndex + 1) % str.length;
        updateText();
        invalidate();
    }
    public void changeColorStr3() {
        currentIndex = (currentIndex + 1) % str.length;
        updateText3();
        invalidate();
    }
}
