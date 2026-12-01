package com.example.intentlab;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 跳转到实验一
        Button btnGoToLab1 = findViewById(R.id.btnGoToLab1);
        btnGoToLab1.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, PhotoPickerActivity.class));
        });

        // 跳转到实验二
        Button btnGoToLab2 = findViewById(R.id.btnGoToLab2);
        btnGoToLab2.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, IntentToolboxActivity.class));
        });

    }
}