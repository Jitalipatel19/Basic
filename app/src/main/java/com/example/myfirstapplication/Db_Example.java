package com.example.myfirstapplication;

import android.Manifest;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

public class Db_Example extends AppCompatActivity implements View.OnClickListener {

    EditText edtname,edtadd;
    Button btnsave,btnview;
    SQLiteDatabase db;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.db_example);

        if(Build.VERSION.SDK_INT>=23)
        {
            if(checkPermission()){
                Toast.makeText(getApplicationContext(), "Persmission Already Granted", Toast.LENGTH_SHORT).show();
                
            }else{
                requestpermissions();
            }
        }

        edtname =(EditText) findViewById(R.id.editText_name);
        edtadd= (EditText) findViewById(R.id.editText_add);

        btnsave = (Button) findViewById(R.id.button_save);
        btnview = (Button) findViewById(R.id.button_view);

        btnsave.setOnClickListener(this);
        btnview.setOnClickListener(this);
    }

    private void requestpermissions() {
        if(ActivityCompat.shouldShowRequestPermissionRationale(Db_Example.this,Manifest.permission.WRITE_EXTERNAL_STORAGE))
        {
            Toast.makeText(getApplicationContext(), "Write External Storage Permission Granted us", Toast.LENGTH_SHORT).show();
            ActivityCompat.requestPermissions(this,new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE},1);
        }else{
            ActivityCompat.requestPermissions(this,new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE},1);

        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if(requestCode==1)
        {
            if(grantResults.length>0 && grantResults[0]==PackageManager.PERMISSION_GRANTED)
            {
                Toast.makeText(getApplicationContext(), "Permission Granted", Toast.LENGTH_SHORT).show();
                createDatabase();
            }else{
                Toast.makeText(getApplicationContext(), "Permission Denied", Toast.LENGTH_SHORT).show();
            }

        }
    }

    private boolean checkPermission() {
        int result = ContextCompat.checkSelfPermission(Db_Example.this, Manifest.permission.WRITE_EXTERNAL_STORAGE);
        if(result == PackageManager.PERMISSION_GRANTED)
        {
            createDatabase();
            return true;
        }else{
            return false;
        }
    }

    private void createDatabase() {
        db = openOrCreateDatabase(Environment.getExternalStorageDirectory().getAbsolutePath()+"/PERSEONDB", Context.MODE_PRIVATE,null);
        db.execSQL("create table if not exists person_detail(id integer primary key autoincrement,p_name varchar,address varchar);");
    }

    @Override
    public void onClick(View view) {
        if(view==btnsave)
        {
            String name = edtname.getText().toString().trim();
            String address = edtadd.getText().toString().trim();

            if(name.equals("") || address.equals(""))
            {
                Toast.makeText(getApplicationContext(), "Please Fill of Field", Toast.LENGTH_SHORT).show();
            }else{
                try {
                    String query = "insert into person_detail(p_name,address) values('"+name+"','"+address+"');";
                    db.execSQL(query);
                    Toast.makeText(getApplicationContext(), "Record Saved ", Toast.LENGTH_SHORT).show();
                    edtname.setText("");
                    edtadd.setText("");
                } catch (SQLException e) {
                    e.printStackTrace();
                    Toast.makeText(getApplicationContext(), "Error insertion"+e.getMessage(), Toast.LENGTH_SHORT).show();
                }
            }

        }

        if(view==btnview)
        {
            Intent i = new Intent(Db_Example.this,View_Record.class);
            startActivity(i);
        }

    }
}
