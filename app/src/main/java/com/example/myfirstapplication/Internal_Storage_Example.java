package com.example.myfirstapplication;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;

public class Internal_Storage_Example extends AppCompatActivity implements View.OnClickListener {
    EditText edtfname,edtdata;
    Button btnsave,btnread;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.internal_storage_example);

        edtfname=(EditText) findViewById(R.id.editText_fname);
        edtdata=(EditText) findViewById(R.id.editText_data);

        btnsave=(Button) findViewById(R.id.button_save);
        btnread=(Button) findViewById(R.id.button_read);

        btnsave.setOnClickListener(this);
        btnread.setOnClickListener(this);

    }

    @Override
    public void onClick(View view) {
        if(view==btnsave)
        {
            String fname=edtfname.getText().toString().trim();
            String data=edtdata.getText().toString().trim();

            FileOutputStream fos;

            try{
                fos=openFileOutput(fname, Context.MODE_PRIVATE);
                fos.write(data.getBytes());
                fos.close();

            } catch (FileNotFoundException e) {
                e.printStackTrace();
            } catch (IOException e) {
                e.printStackTrace();
            }
            Toast.makeText(getApplicationContext(), "FILE SAVED SUCCESSFULLY", Toast.LENGTH_SHORT).show();

        }
        if(view==btnread)
        {
            String fname=edtfname.getText().toString().trim();
            StringBuffer sb= new StringBuffer();


                try {
                    BufferedReader br = new BufferedReader(new InputStreamReader(openFileInput(fname)));
                    String temp="";
                    while ((temp=br.readLine())!=null){
                        sb.append(temp+"\n");
                    }
                } catch (FileNotFoundException e) {
                    e.printStackTrace();
                } catch (IOException e) {
                    e.printStackTrace();
                }
                Toast.makeText(getApplicationContext(),sb.toString(), Toast.LENGTH_SHORT).show();

            }
        }
    }
