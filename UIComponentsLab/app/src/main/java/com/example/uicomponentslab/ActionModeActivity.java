package com.example.uicomponentslab;

import android.graphics.Color;
import android.os.Bundle;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Arrays;

public class ActionModeActivity extends AppCompatActivity {

    ArrayList<String> data=new ArrayList<>(Arrays.asList("ONE","TWO","THREE","FOUR","FIVE"));
    ListView listView;
    ArrayAdapter<String>arrayAdapter;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.listview);
        listView=findViewById(R.id.List);
        arrayAdapter=new ArrayAdapter<>(this,android.R.layout.simple_list_item_1,data){
            @NonNull
            @Override
            public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
                View view=super.getView(position, convertView, parent);
                if (listView.isItemChecked(position)) {
                    view.setBackgroundColor(Color.parseColor("#CCE5FF"));
                } else {
                    view.setBackgroundColor(Color.TRANSPARENT);
                }
                return view;
            }
        };
        listView.setAdapter(arrayAdapter);
        listView.setChoiceMode(ListView.CHOICE_MODE_MULTIPLE_MODAL);
        listView.setMultiChoiceModeListener(new ListView.MultiChoiceModeListener(){


            @Override
            public boolean onActionItemClicked(ActionMode mode, MenuItem item) {
                if (listView.getCheckedItemCount()==0){
                    return true;
                }
                if(item.getItemId()==R.id.confirm){
                    //Toast.makeText(ActionModActivity.this, "点击了确认", Toast.LENGTH_SHORT).show();
                    arrayAdapter.notifyDataSetChanged();
                    mode.finish();
                    return true;
                }
                else if(item.getItemId()==R.id.delete){
                    for(int i=data.size()-1;i>=0;i--){
                        if(listView.isItemChecked(i)){
                            data.remove(i);
                        }
                    }
                    arrayAdapter.notifyDataSetChanged();
                    mode.finish();
                }

                return true;
            }

            @Override
            public boolean onCreateActionMode(ActionMode mode, Menu menu) {
                mode.getMenuInflater().inflate(R.menu.action_menu,menu);
                mode.setTitle("0 SELECTED");
                return true;
            }

            @Override
            public void onDestroyActionMode(ActionMode mode) {


            }

            @Override
            public boolean onPrepareActionMode(ActionMode mode, Menu menu) {
                return false;
            }

            @Override
            public void onItemCheckedStateChanged(ActionMode mode, int position, long id, boolean checked) {
                int count=listView.getCheckedItemCount();
                mode.setTitle(count+" SELECTED");
                arrayAdapter.notifyDataSetChanged();
            }
        });
    }
}
