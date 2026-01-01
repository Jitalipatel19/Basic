package com.example.myfirstapplication;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Set;

public class Bluetooth_Example2 extends AppCompatActivity {
    TextView txtres;
    BluetoothAdapter ba;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.bluetooth_example2);

        ba =  BluetoothAdapter.getDefaultAdapter();

        txtres = (TextView) findViewById(R.id.textView_Res);

        checkBluetoothState();
    }

    private void checkBluetoothState() {
        if(ba == null){
            Toast.makeText(getApplicationContext(), "Bluetooth Not Supported", Toast.LENGTH_SHORT).show();
        }else{
            if(ba.isEnabled()){
                txtres.setText("Bluetooth Paired Device");
                Set<BluetoothDevice> devices = ba.getBondedDevices();
               for(BluetoothDevice device : devices)
                {
                    txtres.append("\n Device :"  + device.getName()+ " ->"+device);
                }
            }else{
                Intent i =  new Intent(BluetoothAdapter.ACTION_REQUEST_ENABLE);
                startActivityForResult(i,1);
            }
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if(requestCode == 1){
            checkBluetoothState();
        }
    }
}
