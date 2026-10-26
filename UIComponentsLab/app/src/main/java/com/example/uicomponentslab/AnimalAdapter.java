package com.example.uicomponentslab;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class AnimalAdapter extends RecyclerView.Adapter<MyViewHolder>{

    List<Animal>animals=new ArrayList<>();

    public AnimalAdapter(List<Animal>animals){
        this.animals=animals;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(parent.getContext()).inflate(R.layout.animal, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        Animal animal=animals.get(position);
        holder.textView.setText(animal.getName());
        holder.imageView.setImageResource(animal.getPic());

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //notifyDataSetChanged();
                //v.setBackgroundColor(Color.RED);
                Toast.makeText(v.getContext(),holder.textView.getText().toString(),Toast.LENGTH_SHORT).show();
            }
        });

    }

    @Override
    public int getItemCount() {
        return animals.size();
    }

    public void addAnimal(Animal animal){
        animals.add(animal);
        notifyItemInserted(animals.size()-1);
    }
}
