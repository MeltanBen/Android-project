package com.example.uicomponentslab;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btn1 = findViewById(R.id.btnTask1);
        Button btn2 = findViewById(R.id.btnTask2);
        Button btn3 = findViewById(R.id.btnTask3);
        Button btn4 = findViewById(R.id.btnTask4);
        Button btn5 = findViewById(R.id.btnTask5);

        btn1.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, ListViewActivity.class))
        );

        btn2.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, DialogActivity.class))
        );


        btn3.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, MenuActivity.class))
        );


        btn4.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, ActionModeActivity.class))
        );

        btn5.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, RecyclerActivity.class))
        );
    }
}