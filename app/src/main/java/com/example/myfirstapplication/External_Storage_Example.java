package com.example.myfirstapplication;

import android.os.Bundle;
import android.os.Environment;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class External_Storage_Example extends AppCompatActivity implements View.OnClickListener {

    EditText edtfname,edtdata;
    Button btnsave,btnread;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.exrternal_storage_example);
        edtfname =(EditText) findViewById(R.id.editText_fname);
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
            Toast.makeText(getApplicationContext(), Environment.getExternalStorageDirectory().getAbsolutePath().toString(), Toast.LENGTH_SHORT).show();

            String fname= edtfname.getText().toString().trim();
            String data= edtdata.getText().toString().trim();


            File myfile = new File(Environment.getExternalStorageDirectory().getAbsolutePath()+"/"+fname);

            try {
                myfile.createNewFile();

                FileOutputStream fos = new FileOutputStream(myfile);

                OutputStreamWriter osw = new OutputStreamWriter(fos);
                osw.append(data);
                osw.close();

                fos.close();

                Toast.makeText(getApplicationContext(), "File Saved Successfully", Toast.LENGTH_SHORT).show();
            } catch (IOException e) {
                e.printStackTrace();
            }


        }

        if(view==btnread)
        {
            String fname=edtfname.getText().toString().trim();

            String temp ="";
            StringBuffer sb= new StringBuffer();

            File myfile = new File(Environment.getExternalStorageDirectory().getAbsolutePath()+"/"+fname);

            try {
                FileInputStream fis = new FileInputStream(myfile);

                BufferedReader br = new BufferedReader(new InputStreamReader(fis));

                while ((temp=br.readLine())!=null)
                {
                   sb.append(temp+"\n");
                }
                br.close();
                fis.close();
                Toast.makeText(getApplicationContext(),sb.toString(), Toast.LENGTH_SHORT).show();
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            } catch (IOException e) {
                e.printStackTrace();
            }

        }

    }
}
