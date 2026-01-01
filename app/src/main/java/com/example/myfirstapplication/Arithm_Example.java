package com.example.myfirstapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import android.widget.ToggleButton;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class Arithm_Example extends AppCompatActivity {
    EditText edtno1,edtno2;
    Button btnsum,btnsub,btnmul,btndiv;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.arithm_example);
        edtno1=(EditText) findViewById(R.id.edtno1);
        edtno2=(EditText) findViewById(R.id.edtno2);
        btnsum=(Button) findViewById(R.id.button_sum);
        btnsub=(Button)findViewById(R.id.button_sub);
        btnmul=(Button)findViewById(R.id.button_multi);
        btndiv=(Button)findViewById(R.id.button_div);
        btnsum.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int a,b,ans;
                a=Integer.parseInt(edtno1.getText().toString());
                b=Integer.parseInt(edtno2.getText().toString());
                ans=a+b;
                Toast.makeText(getApplicationContext(), "Sum="+ans, Toast.LENGTH_SHORT).show();
            }
        });
        btnsub.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int a,b,ans;
                a=Integer.parseInt(edtno1.getText().toString());
                b=Integer.parseInt(edtno2.getText().toString());
                ans=a-b;
                Toast.makeText(getApplicationContext(), "Sub="+ans, Toast.LENGTH_SHORT).show();
            }
        });
        btnmul.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int a,b,ans;
                a=Integer.parseInt(edtno1.getText().toString());
                b=Integer.parseInt(edtno2.getText().toString());
                ans=a*b;
                Toast.makeText(getApplicationContext(), "Mul="+ans, Toast.LENGTH_SHORT).show();

            }
        });
        btndiv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int a,b,ans;
                a=Integer.parseInt(edtno1.getText().toString());
                b=Integer.parseInt(edtno2.getText().toString());
                ans=a/b;
                Toast.makeText(getApplicationContext(), "Div="+ans, Toast.LENGTH_SHORT).show();
            }
        });

    }
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_menu,menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        Intent i;
        switch (item.getItemId())
        {
            case R.id.actv_example:
                i=new Intent(getApplicationContext(),Actv_Example.class);
                startActivity(i);
                return true;
            case R.id.alert_example:
                i=new Intent(getApplicationContext(),Alert_Example.class);
                startActivity(i);
                return true;
            case R.id.analog_digital:
                i=new Intent(getApplicationContext(),Analog_Digital_Example.class);
                startActivity(i);
                return true;
            case R.id.checkbox_example:
                i=new Intent(getApplicationContext(),Checkbox_Example.class);
                startActivity(i);
                return true;
            case R.id.custom_toast:
                i=new Intent(getApplicationContext(),Custom_Toast_Example.class);
                startActivity(i);
                return true;
            case R.id.dpicker:
                i=new Intent(getApplicationContext(),DatePicker_Example.class);
                startActivity(i);
                return true;
            case R.id.first_activity:
                i=new Intent(getApplicationContext(),First_Activity.class);
                startActivity(i);
                return true;
            case R.id.if_example:
                i=new Intent(getApplicationContext(),If_Example.class);
                startActivity(i);
                return true;
            case R.id.implicit_intent_example:
                i=new Intent(getApplicationContext(),Implicit_Itent_Example.class);
                startActivity(i);
                return true;
            case R.id.mainactivity:
                i=new Intent(getApplicationContext(),MainActivity.class);
                startActivity(i);
                return true;
            case R.id.one_activity:
                i=new Intent(getApplicationContext(),One_Activity.class);
                startActivity(i);
                return true;
            case R.id.rbar_example:
                i=new Intent(getApplicationContext(),Ratingbar_Example.class);
                startActivity(i);
                return true;
            case R.id.pbar_example:
                i=new Intent(getApplicationContext(),ProgressBar_Example.class);
                startActivity(i);
                return true;
            case R.id.screen_orientation_example:
                i=new Intent(getApplicationContext(),Screen_Oreintation_Exaample.class);
                startActivity(i);
                return true;
            case R.id.seekbar_example:
                i=new Intent(getApplicationContext(),Seekbar_Example.class);
                startActivity(i);
                return true;
            case R.id.spinner:
                i=new Intent(getApplicationContext(),Spinner_Example.class);
                startActivity(i);
                return true;
            case R.id.tpicker:
                i=new Intent(getApplicationContext(),TimePicker_Example.class);
                startActivity(i);
                return true;
            case R.id.toggle_button:
                i=new Intent(getApplicationContext(), ToggleButton.class);
                startActivity(i);
                return true;
            case R.id.while_example:
                i=new Intent(getApplicationContext(),While_Example.class);
                startActivity(i);
                return true;
            case R.id.switch_example:
                i=new Intent(getApplicationContext(),Switch_Example.class);
                startActivity(i);
                return true;
            default:
                return super.onOptionsItemSelected(item);





        }


    }
}
