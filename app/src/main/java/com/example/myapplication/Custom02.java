package com.example.myapplication;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

import androidx.annotation.Nullable;

//public class Custom02 extends View {
//    int color; //この行を追加
//    public Custom02(Context context, @Nullable AttributeSet attrs) {
//        super(context, attrs);
//        color = Color.YELLOW; //この行を追加
//    }
//    public void changeColor(){ //この行を追加
//        color = Color.CYAN; //この行を追加
//        invalidate(); //この行を追加
//    } //この行を追加
//    @Override
//    public void onDraw(Canvas canvas){
//        Paint paint = new Paint();
//        paint.setColor(color); //この行を変更(引数部分)
//        canvas.drawCircle(100,100,100,paint);
//    }
//}

public class Custom02 extends View {
    int color; //この行を追加
    int radi=50; //この行を追加

    public static int colNo=0;
    int[] col={Color.BLUE,Color.GREEN,Color.RED};

    public Custom02(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        color = Color.BLUE; //この行を追加
    }
    public void changeColor(int num){ //この行を追加
        //colNo++;
        if(num<30) {
            color = col[num / 10]; //この行を追加
        }
        invalidate(); //この行を追加
    } //この行を追加
    public void changeBig(){ //この行を追加
        radi+=2; //この行を追加
        invalidate(); //この行を追加
    } //この行を追加
    public void changeSmall(){ //この行を追加
        radi-=2; //この行を追加
        invalidate(); //この行を追加
    } //この行を追加
    @Override //この行を追加
    public void onDraw(Canvas canvas){ //この行を追加
        Paint paint = new Paint(); //この行を追加
        //paint.setColor(Color.YELLOW); //この行を追加
        paint.setColor(color); //この行を変更(引数部分)
        canvas.drawCircle(100,100,radi,paint); //この行を追加
    } //この行を追加
}