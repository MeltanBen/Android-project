package com.example.uicomponentslab;

import android.graphics.Color;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.ColorRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class MenuActivity extends AppCompatActivity {
    private TextView tvTest;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.menu);
        tvTest=findViewById(R.id.Test_TV);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id=item.getItemId();
        if(id==R.id.menu_normal){
            Toast.makeText(this, "点击了普通菜单项", Toast.LENGTH_SHORT).show();
        }
        else if(id==R.id.font_small){
            tvTest.setTextSize(10);

        }
        else if(id==R.id.font_medium){
            tvTest.setTextSize(16);

        }
        else if(id==R.id.font_large){
            tvTest.setTextSize(20);

        }
        else if(id==R.id.font_red){
            tvTest.setTextColor(Color.RED);

        }
        else if(id==R.id.font_black){
            tvTest.setTextColor(Color.BLACK);

        }
        return super.onOptionsItemSelected(item);
    }
}
