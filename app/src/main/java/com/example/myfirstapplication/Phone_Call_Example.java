package com.example.myfirstapplication;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class Phone_Call_Example extends AppCompatActivity implements View.OnClickListener {
   EditText edtmno;
   Button btncall;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.phonecall_example);

        edtmno = (EditText) findViewById(R.id.editText_mno);
        btncall = (Button) findViewById(R.id.button_call);

        btncall.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        if(view == btncall)
        {
            String mno = edtmno.getText().toString().trim();
            Intent i = new Intent(Intent.ACTION_CALL);
            i.setData(Uri.parse("tel:"+mno));
            startActivity(i);
        }
    }
}
