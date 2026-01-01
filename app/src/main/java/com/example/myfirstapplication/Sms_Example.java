package com.example.myfirstapplication;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.telephony.SmsManager;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class Sms_Example extends AppCompatActivity implements View.OnClickListener {
   EditText edtmno,edtmsg;
   Button btnsend;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.sms_example);

        edtmno = (EditText) findViewById(R.id.editText_mno);
        edtmsg = (EditText) findViewById(R.id.editText_msg);

        btnsend = (Button) findViewById(R.id.button_send);

        btnsend.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        if(view == btnsend)
        {
            String mno = edtmno.getText().toString().trim();
            String msg = edtmsg.getText().toString().trim();

            Intent i = new Intent(getApplicationContext(),Sms_Example.class);
            PendingIntent pi = PendingIntent.getActivity(getApplicationContext(),0,i,0);

            SmsManager sm = SmsManager.getDefault();
            sm.sendTextMessage(mno,null,msg,pi,null);
            Toast.makeText(this, "Sms Send Successfully", Toast.LENGTH_SHORT).show();
        }
    }
}
