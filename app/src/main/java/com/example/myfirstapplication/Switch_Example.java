package com.example.myfirstapplication;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.Switch;
import android.widget.ToggleButton;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

public class Switch_Example extends AppCompatActivity {

    Switch swt1,swt2,swt3,swt4,swt5;

    ConstraintLayout clayout;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.switch_example);

        swt1=(Switch) findViewById(R.id.switch1);
        swt2=(Switch) findViewById(R.id.switch2);
        swt3=(Switch) findViewById(R.id.switch3);
        swt4=(Switch) findViewById(R.id.switch4);
        swt5=(Switch) findViewById(R.id.switch5);

        clayout=(ConstraintLayout) findViewById(R.id.constraint_layout);

        swt1.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
                if(b)
                {
                 clayout.setBackgroundColor(Color.RED);
                 swt2.setChecked(false);
                 swt3.setChecked(false);
                 swt4.setChecked(false);
                 swt5.setChecked(false);
                }else{
                    if(!(swt2.isChecked() || swt3.isChecked() || swt4.isChecked() || swt5.isChecked()))
                    {
                        clayout.setBackgroundColor(Color.WHITE);
                    }
                }
            }
        });

        swt2.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
                if(b)
                {
                    clayout.setBackgroundColor(Color.GREEN);
                    swt1.setChecked(false);
                    swt3.setChecked(false);
                    swt4.setChecked(false);
                    swt5.setChecked(false);
                }else{
                    if(!(swt1.isChecked() || swt3.isChecked() || swt4.isChecked() || swt5.isChecked()))
                    {
                        clayout.setBackgroundColor(Color.WHITE);
                    }
                }
            }
        });

        swt3.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
                if(b)
                {
                    clayout.setBackgroundColor(Color.BLUE);
                    swt2.setChecked(false);
                    swt1.setChecked(false);
                    swt4.setChecked(false);
                    swt5.setChecked(false);
                }else {
                    if(!(swt2.isChecked() || swt1.isChecked() || swt4.isChecked() || swt5.isChecked()))
                    {
                        clayout.setBackgroundColor(Color.WHITE);
                    }

                }
            }
        });

        swt4.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
                if(b)
                {
                   clayout.setBackgroundColor(Color.MAGENTA);
                    swt2.setChecked(false);
                    swt3.setChecked(false);
                    swt1.setChecked (false);
                    swt5.setChecked(false);
                }else{
                    if(!(swt2.isChecked() || swt3.isChecked() || swt5.isChecked() || swt1.isChecked()))
                    {
                        clayout.setBackgroundColor(Color.WHITE);
                    }
                }
            }
        });

        swt5.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
                if(b)
                {
                    clayout.setBackgroundColor(Color.YELLOW);
                    swt1.setChecked(false);
                    swt2.setChecked(false);
                    swt3.setChecked (false);
                    swt4.setChecked (false);
                }else{
                    if(!(swt1.isChecked() || swt2.isChecked() || swt3.isChecked() || swt4.isChecked())){
                        clayout.setBackgroundColor(Color.WHITE);
                    }
                }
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
