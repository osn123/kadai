package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    int value=0,value3=0 ;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
//        setContentView(new Custom01(this));
        //setContentView(new Custom03(this));

//        Pic pic = findViewById(R.id.view3);

        Custom03 custom03 = findViewById(R.id.view3);
        TextView textView = findViewById(R.id.textView);
        TextView textView3 = findViewById(R.id.textView3);

        Custom02 custom02 = findViewById(R.id.view);
        Button button = findViewById(R.id.button);
        Button button2 = findViewById(R.id.button2); //この行を追加

//        ImageView View2= findViewById(R.id.imageView2);

//        button.setOnClickListener(new View.OnClickListener() { //この行を追加
//            @Override //この行を追加
//            public void onClick(View view) { //この行を追加
//
//                custom02.changeColor(); //この行を追加
//            } //この行を追加
//        });
//
//        button2.setOnClickListener(new View.OnClickListener() { //この行を追加
//            @Override //この行を追加
//            public void onClick(View view) { //この行を追加
//                custom02.changeBig(); //この行を追加
////                View2.changeBig();
//            } //この行を追加
//        }); //この行を追加


        button.setOnClickListener(new View.OnClickListener() { //この行を追加
            @Override //この行を追加
            public void onClick(View view) { //この行を追加
                custom02.changeColor(value); //この行を追加
               // textView.setText(String.valueOf(value)); //この行を追加
                custom03.setTextView(textView);
                //  custom02.changeSmall(); //この行を追加
                custom03.changeColorStr(); //この行を追加
                custom02.changeBig(); //この行を追加

                textView.setText(String.valueOf(value++)); //この行を追加

            } //この行を追加
        }); //この行を追加

        button2.setOnClickListener(new View.OnClickListener() { //この行を追加
            @Override //この行を追加
            public void onClick(View view) { //この行を追加
//                custom02.changeBig(); //この行を追加
                custom02.changeColor(value3); //この行を追加
                custom03.setTextView3(textView3);
                custom03.changeColorStr3(); //この行を追加

                textView3.setText(String.valueOf(value3++)); //この行を追加

            } //この行を追加
        }); //この行を追加



    }
}