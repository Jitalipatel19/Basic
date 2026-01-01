package com.example.myfirstapplication;

import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.os.Environment;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class View_Record extends AppCompatActivity implements View.OnClickListener {

   EditText edtid,edtname,edtaddress;
   Button btnprev,btnupdate,btnnext,btndelete;
   SQLiteDatabase db;
   Cursor c;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.view_record);

        opendatabase();

        edtid =(EditText) findViewById(R.id.editText_ID);
        edtname=(EditText) findViewById(R.id.editText_name);
        edtaddress=(EditText) findViewById(R.id.editText_address);

        btnprev= (Button) findViewById(R.id.button_prev);
        btnupdate = (Button) findViewById(R.id.button_update);
        btnnext = (Button) findViewById(R.id.button_next);
        btndelete = (Button) findViewById(R.id.button_delete);

        btnprev.setOnClickListener(this);
        btnupdate.setOnClickListener(this);
        btnnext.setOnClickListener(this);
        btndelete.setOnClickListener(this);

        c = db.rawQuery("select * from person_detail",null);
        c.moveToFirst();
        showData();

    }

    private void showData() {
            String id = c.getString(0);
            String name = c.getString(2);
            String add = c.getString(2);

           edtid.setText(id);
            edtname.setText(name);
            edtaddress.setText(add);

    }

    private void opendatabase() {
        db = openOrCreateDatabase(Environment.getExternalStorageDirectory().getAbsolutePath()+"/PERSEONDB", Context.MODE_PRIVATE,null);


    }

    @Override
    public void onClick(View view) {
        if(view==btnprev)
        {
            if(!c.isFirst())
            {
                c.moveToPrevious();
            }
            showData();

        }

        if(view == btnnext)
        {
            if(!c.isLast())
            {
                c.moveToNext();
            }
            showData();
        }

        if (view == btnupdate)
        {
            String id = edtid.getText().toString().trim();
            String name = edtname.getText().toString().trim();
            String address = edtaddress.getText().toString().trim();

            if(id.equals("")||name.equals("") || address.equals(""))
            {
                Toast.makeText(getApplicationContext(), "Please Fill of Field", Toast.LENGTH_SHORT).show();
            }else{
                try {
                    String query = "update  person_detail set p_name='"+name+"',address='"+address+"' where id = "+id+";";
                    db.execSQL(query);
                    Toast.makeText(getApplicationContext(), "Record Updated ", Toast.LENGTH_SHORT).show();
                    c=db.rawQuery("select * from person_detail",null);
                } catch (SQLException e) {
                    e.printStackTrace();
                    Toast.makeText(getApplicationContext(), "Error insertion"+e.getMessage(), Toast.LENGTH_SHORT).show();
                }
            }
        }

        if(view == btndelete)
        {
            String id = edtid.getText().toString().trim();


            if(id.equals(""))
            {
                Toast.makeText(getApplicationContext(), "Please Fill of Field", Toast.LENGTH_SHORT).show();
            }else{
                try {
                    String query = "delete from person_detail where id="+id;
                    db.execSQL(query);
                    Toast.makeText(getApplicationContext(), "Record Deleted ", Toast.LENGTH_SHORT).show();

                } catch (SQLException e) {
                    e.printStackTrace();
                    Toast.makeText(getApplicationContext(), "Error In Deletation"+e.getMessage(), Toast.LENGTH_SHORT).show();
                }
            }

        }
    }
}
