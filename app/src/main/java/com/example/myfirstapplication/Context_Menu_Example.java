package com.example.myfirstapplication;

import android.graphics.Color;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Adapter;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class Context_Menu_Example extends AppCompatActivity  {

   ListView lview1;

   String name[]={"JITALI","RIDDHI","ABHILASHA","SEJAL","DIVYANSHI"};

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.context_menu);

        lview1=(ListView) findViewById(R.id.listview1);

        ArrayAdapter aa=new ArrayAdapter(this, android.R.layout.simple_list_item_1,name);
        lview1.setAdapter(aa);

        registerForContextMenu(lview1);

    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);

        menu.setHeaderTitle("SELECT COLOR");
        menu.add(0,v.getId(),0,"RED");
        menu.add(0,v.getId(),0,"GREEN");
        menu.add(0,v.getId(),0,"BLUE");

    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
       // return super.onContextItemSelected(item);
        AdapterView.AdapterContextMenuInfo info= (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();

        if(item.getTitle()=="RED")
        {
            for(int i=0;i<lview1.getCount();i++)
            {
                if(i==((int)info.id))
                {
                    lview1.getChildAt(i).setBackgroundColor(Color.RED);
                }else{
                    lview1.getChildAt(i).setBackgroundColor(Color.WHITE);
                }
            }
        }
        else if(item.getTitle()=="GREEN")
        {
            for(int i=0;i<lview1.getCount();i++)
            {
                if(i==((int)info.id))
                {
                    lview1.getChildAt(i).setBackgroundColor(Color.GREEN);
                }else{
                    lview1.getChildAt(i).setBackgroundColor(Color.WHITE);
                }
            }
        }
        else if(item.getTitle()=="BLUE"){
            for(int i=0;i<lview1.getCount();i++)
            {
                if(i==((int)info.id))
                {
                    lview1.getChildAt(i).setBackgroundColor(Color.BLUE);
                }else{
                    lview1.getChildAt(i).setBackgroundColor(Color.WHITE);
                }
            }
        }
        else{
            return false;
        }
        return true;
        }

    }


