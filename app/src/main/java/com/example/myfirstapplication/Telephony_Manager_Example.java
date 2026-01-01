package com.example.myfirstapplication;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.telephony.TelephonyManager;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class Telephony_Manager_Example extends AppCompatActivity {
    TextView txtres;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.telephony_manager_example);

        txtres = (TextView) findViewById(R.id.textView_Res);

        TelephonyManager tm = (TelephonyManager) getSystemService(Context.TELEPHONY_SERVICE);
        String imeino = "";
        String subscriberid = tm.getSubscriberId();
        String simserialno = tm.getSimSerialNumber();
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
          //  imeino = tm.getImei();
        }
        StringBuffer sb = new StringBuffer();
        //sb.append("IMEI no:").append(imeino);
        //sb.append("Subscriberid no").append(subscriberid);
        sb.append("SimSerial no").append(simserialno);
        txtres.setText(sb.toString());
    }
}
