package com.example.myfirstapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class Email_Example extends AppCompatActivity implements View.OnClickListener {
   EditText edtemailto,edtsub,edtmsg;
   Button btnsend;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.email_example);

        edtemailto = (EditText) findViewById(R.id.editTextT_email);
        edtsub = (EditText) findViewById(R.id.editText_subject);
        edtmsg = (EditText) findViewById(R.id.editText_emailbody);

        btnsend = (Button) findViewById(R.id.button_send);

        btnsend.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        if(view == btnsend){
            String toemail = edtemailto.getText().toString().trim();
            String emailsub = edtsub.getText().toString().trim();
            String emailbody = edtmsg.getText().toString().trim();

            Intent i = new Intent(Intent.ACTION_SEND);
            i.putExtra(Intent.EXTRA_EMAIL,new String[]{toemail});
            i.putExtra(Intent.EXTRA_SUBJECT,emailsub);
            i.putExtra(Intent.EXTRA_TEXT,emailbody);
            i.setType("message/rfc822");
            startActivity(Intent.createChooser(i,"Choose Email App"));
        }
    }
}
