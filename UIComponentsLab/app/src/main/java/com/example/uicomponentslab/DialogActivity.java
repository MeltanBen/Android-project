package com.example.uicomponentslab;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class DialogActivity extends AppCompatActivity {
    Button button;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.button);
        findViewById(R.id.login).setOnClickListener(v->{
            View view = LayoutInflater.from(this).inflate(R.layout.dialog, null);
            new AlertDialog.Builder(this)
                    .setView(view)
                    .setNegativeButton("Cancel",null)
                    .setPositiveButton("Login",null)
                    .show();
        });



    }
}
