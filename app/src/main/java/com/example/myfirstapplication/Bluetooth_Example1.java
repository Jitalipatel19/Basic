package com.example.myfirstapplication;

import android.bluetooth.BluetoothAdapter;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class Bluetooth_Example1 extends AppCompatActivity implements View.OnClickListener {
   Button btnon,btndis,btnoff;
   BluetoothAdapter ba;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.bluetooth_example1);

        ba = BluetoothAdapter.getDefaultAdapter() ;

        if (ba == null){
            Toast.makeText(getApplicationContext(), "Bluetooth Not Supported", Toast.LENGTH_SHORT).show();
        }

    btnon = (Button) findViewById(R.id.button_on);
        btnoff = (Button) findViewById(R.id.button_off);
        btndis = (Button) findViewById(R.id.button_discoverable);

        btnon.setOnClickListener(this);
        btnoff.setOnClickListener(this);
        btndis.setOnClickListener(this);

    }

    @Override
    public void onClick(View view) {
        if(view == btnon)
        {
            if(ba.isEnabled()) {
                Toast.makeText(getApplicationContext(), "Bluetooth Enabled", Toast.LENGTH_SHORT).show();
            }else {
                Intent i = new Intent(BluetoothAdapter.ACTION_REQUEST_ENABLE);
                startActivityForResult(i,101);
            }

        }

        if(view == btndis){
            if(ba.isDiscovering()){
                Toast.makeText(getApplicationContext(), "Already Discovered", Toast.LENGTH_SHORT).show();

            }else {
                Intent i = new Intent(BluetoothAdapter.ACTION_REQUEST_DISCOVERABLE);
                startActivityForResult(i,102);

            }

        }
        if(view == btnoff){
            ba.disable();
            Toast.makeText(getApplicationContext(), "Bluetooth Disabled", Toast.LENGTH_SHORT).show();
        }

    }
}


