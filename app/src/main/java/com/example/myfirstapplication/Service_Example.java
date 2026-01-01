package com.example.myfirstapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class Service_Example extends AppCompatActivity implements View.OnClickListener {
    Button btnstart,btnstop;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.service_example);

        btnstart = (Button) findViewById(R.id.button_startact);
        btnstop = (Button) findViewById(R.id.button_stopact);

        btnstart.setOnClickListener(this);
        btnstop.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        if(view == btnstart)
        {
            startService(new Intent(getBaseContext(),MyService.class));

        }

        if(view == btnstop)
        {
           stopService(new Intent(getBaseContext(),MyService.class));
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Toast.makeText(getApplicationContext(), "My  Service is stopped...", Toast.LENGTH_SHORT).show();
    }
}
