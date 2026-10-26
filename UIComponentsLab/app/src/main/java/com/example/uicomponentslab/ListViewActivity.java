package com.example.uicomponentslab;

import static android.app.NotificationManager.IMPORTANCE_DEFAULT;
import static android.app.NotificationManager.IMPORTANCE_HIGH;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ListViewActivity extends AppCompatActivity {
    private String[] names = new String[]{"Lion", "Tiger", "Monkey","Dog","Cat","Elephant"};
    private int[]imgIds=new int[]{R.drawable.lion,R.drawable.tiger,R.drawable.monkey,R.drawable.dog,R.drawable.cat,R.drawable.elephant};

    int p=-1;
    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.listview);
        requestPermissions(new String[]{android.Manifest.permission.POST_NOTIFICATIONS}, 1);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel animal=new NotificationChannel("animalchannel","animal",IMPORTANCE_HIGH);
            NotificationManager nm=getSystemService(NotificationManager.class);
            nm.createNotificationChannel(animal);
        }

        List<Map<String,Object>> listitem=new ArrayList<Map<String,Object>>();
        for(int i=0;i<names.length;i++){
            Map<String,Object>showitem=new HashMap<String,Object>();
            showitem.put("img",imgIds[i]);
            showitem.put("name",names[i]);
            listitem.add(showitem);
        }


        SimpleAdapter myAdapter=new SimpleAdapter(getApplicationContext(),listitem,R.layout.animal,
                new String[]{"name","img"},new int[]{R.id.name,R.id.image});
        ListView listView=(ListView) findViewById(R.id.List);
        listView.setAdapter(myAdapter);
        listView.setOnItemClickListener((parent, view, position, id) -> {
            Toast.makeText(ListViewActivity.this, names[position], Toast.LENGTH_SHORT).show();
            view.setBackgroundColor(Color.RED);
            if(p!=-1){
                View last=parent.getChildAt(p);
                if (last != null) {
                    last.setBackgroundColor(Color.WHITE);
                }
            }
            p=position;
            NotificationCompat.Builder builder=new NotificationCompat.Builder(this,"animalchannel")
                    .setSmallIcon(R.mipmap.ic_launcher)
                    .setContentTitle(names[position])
                    .setContentText("选中了"+names[position])
                    .setPriority(NotificationCompat.PRIORITY_HIGH);
            NotificationManager n=(NotificationManager) getSystemService(NOTIFICATION_SERVICE);
            n.notify(1,builder.build());
        });


    }
}
