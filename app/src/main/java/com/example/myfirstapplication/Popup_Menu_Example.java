package com.example.myfirstapplication;

import android.graphics.Color;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.PopupMenu;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

public class Popup_Menu_Example extends AppCompatActivity implements View.OnClickListener {
    Button btnview;
    ConstraintLayout clayout1;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.popup_menu_example);

        btnview=(Button) findViewById(R.id.button_view);
        clayout1=(ConstraintLayout) findViewById(R.id.clayout1);

        btnview.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        if(view==btnview)
        {
            PopupMenu pm = new PopupMenu(Popup_Menu_Example.this,btnview);
            pm.getMenuInflater().inflate(R.menu.popup_menu,pm.getMenu());

            pm.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                @Override
                public boolean onMenuItemClick(MenuItem menuItem) {
                    if(menuItem.getTitle().equals("RED"))
                    {
                        btnview.setBackgroundColor(Color.RED);
                        clayout1.setBackgroundColor(Color.WHITE);
                        return true;
                    }else if(menuItem.getTitle().equals("GREEN"))
                    {
                        btnview.setBackgroundColor(Color.MAGENTA);
                        clayout1.setBackgroundColor(Color.GREEN);
                        return true;
                    }else if(menuItem.getTitle().equals("BLUE"))
                    {
                        btnview.setBackgroundColor(Color.BLUE);
                        clayout1.setBackgroundColor(Color.BLUE);
                        return true;
                    }
                    return false;
                }
            });
            pm.show();
        }
        }
}
