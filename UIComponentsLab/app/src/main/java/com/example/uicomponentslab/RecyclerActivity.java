package com.example.uicomponentslab;

import android.os.Bundle;
import android.view.View;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class RecyclerActivity extends AppCompatActivity {

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.recyclerview);
        List<Animal>animals=new ArrayList<>();
        animals.add(new Animal("Tiger",R.drawable.tiger));
        animals.add(new Animal("Lion",R.drawable.lion));
        animals.add(new Animal("Cat",R.drawable.cat));

        RecyclerView recyclerView=findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        AnimalAdapter adapter=new AnimalAdapter(animals);
        recyclerView.setAdapter(adapter);

        findViewById(R.id.btnAdd).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                adapter.addAnimal(new Animal("Dog",R.drawable.dog));
            }
        });
    }
}
